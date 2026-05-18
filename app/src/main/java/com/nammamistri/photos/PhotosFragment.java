package com.nammamistri.photos;

import android.Manifest;
import android.app.AlertDialog;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.nammamistri.R;
import com.nammamistri.database.AppDatabase;
import com.nammamistri.database.SitePhoto;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * PhotosFragment - Site photo gallery.
 *
 * Users can:
 *   - Capture a new photo using the camera
 *   - Pick a photo from the gallery
 *   - View all site photos in a grid
 *   - Add captions and categories to photos
 */
public class PhotosFragment extends Fragment {

    private RecyclerView recyclerPhotos;
    private PhotoAdapter photoAdapter;
    private TextView tvEmptyState, tvPhotoCount;
    private List<SitePhoto> photoList = new ArrayList<>();

    private AppDatabase database;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    // URI for the photo being captured by camera
    private Uri cameraImageUri;
    private String currentPhotoPath;

    // --- Activity Result Launchers ---

    // Camera launcher - called after user takes a photo
    private final ActivityResultLauncher<Uri> cameraLauncher =
            registerForActivityResult(new ActivityResultContracts.TakePicture(), success -> {
                if (success && currentPhotoPath != null) {
                    showSavePhotoDialog(currentPhotoPath);
                } else {
                    Toast.makeText(getContext(), "Photo capture cancelled", Toast.LENGTH_SHORT).show();
                }
            });

    // Gallery launcher - called after user picks a photo
    private final ActivityResultLauncher<String> galleryLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    // Copy the selected image to app storage
                    String savedPath = copyImageToAppStorage(uri);
                    if (savedPath != null) {
                        showSavePhotoDialog(savedPath);
                    }
                }
            });

    // Permission launcher for camera
    private final ActivityResultLauncher<String[]> permissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> {
                boolean cameraGranted = Boolean.TRUE.equals(result.get(Manifest.permission.CAMERA));
                if (cameraGranted) {
                    openCamera();
                } else {
                    Toast.makeText(getContext(),
                            "Camera permission is needed to take photos", Toast.LENGTH_SHORT).show();
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_photos, container, false);

        database = AppDatabase.getInstance(requireContext());

        // Setup RecyclerView as a 2-column grid
        recyclerPhotos = view.findViewById(R.id.recycler_photos);
        recyclerPhotos.setLayoutManager(new GridLayoutManager(getContext(), 2));
        photoAdapter = new PhotoAdapter(photoList, this::onPhotoLongClick);
        recyclerPhotos.setAdapter(photoAdapter);

        tvEmptyState = view.findViewById(R.id.tv_empty_photos);
        tvPhotoCount = view.findViewById(R.id.tv_photo_count);

        // FAB to add photo (shows camera/gallery choice)
        FloatingActionButton fabAddPhoto = view.findViewById(R.id.fab_add_photo);
        fabAddPhoto.setOnClickListener(v -> showPhotoSourceDialog());

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadPhotos();
    }

    /**
     * Shows a dialog to choose between Camera and Gallery.
     */
    private void showPhotoSourceDialog() {
        String[] options = {"📷 Take Photo", "🖼️ Choose from Gallery"};
        new AlertDialog.Builder(requireContext())
                .setTitle("Add Site Photo")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        checkCameraPermissionAndOpen();
                    } else {
                        openGallery();
                    }
                })
                .show();
    }

    /**
     * Check camera permission before opening camera.
     */
    private void checkCameraPermissionAndOpen() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            openCamera();
        } else {
            permissionLauncher.launch(new String[]{Manifest.permission.CAMERA});
        }
    }

    /**
     * Creates a temporary image file and opens the camera.
     */
    private void openCamera() {
        try {
            File photoFile = createImageFile();
            currentPhotoPath = photoFile.getAbsolutePath();
            cameraImageUri = FileProvider.getUriForFile(
                    requireContext(),
                    requireContext().getPackageName() + ".fileprovider",
                    photoFile
            );
            cameraLauncher.launch(cameraImageUri);
        } catch (IOException e) {
            Toast.makeText(getContext(), "Error creating image file", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Opens the gallery to pick an image.
     */
    private void openGallery() {
        galleryLauncher.launch("image/*");
    }

    /**
     * Creates a unique image file in the app's pictures directory.
     */
    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
                .format(new Date());
        String imageFileName = "SITE_" + timeStamp;
        File storageDir = requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        return File.createTempFile(imageFileName, ".jpg", storageDir);
    }

    /**
     * Copies a gallery image URI to app's private storage.
     * Returns the new file path, or null on failure.
     */
    private String copyImageToAppStorage(Uri sourceUri) {
        try {
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
                    .format(new Date());
            File destFile = new File(
                    requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES),
                    "SITE_" + timeStamp + ".jpg"
            );

            // Copy bytes from source URI to destination file
            try (java.io.InputStream in = requireContext().getContentResolver().openInputStream(sourceUri);
                 java.io.OutputStream out = new java.io.FileOutputStream(destFile)) {
                if (in == null) return null;
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
            }
            return destFile.getAbsolutePath();
        } catch (IOException e) {
            Toast.makeText(getContext(), "Error saving image", Toast.LENGTH_SHORT).show();
            return null;
        }
    }

    /**
     * Shows a dialog to add caption and category before saving the photo.
     */
    private void showSavePhotoDialog(String filePath) {
        View dialogView = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_save_photo, null);

        EditText etCaption = dialogView.findViewById(R.id.et_photo_caption);

        // Category options
        String[] categories = {"General", "Foundation", "Walls", "Roof", "Plumbing",
                "Electrical", "Finishing", "Other"};

        // Simple spinner for category (using AlertDialog list)
        final String[] selectedCategory = {"General"};

        new AlertDialog.Builder(requireContext())
                .setTitle("Save Photo")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String caption = etCaption.getText().toString().trim();
                    savePhoto(filePath, caption, selectedCategory[0]);
                })
                .setNegativeButton("Cancel", (dialog, which) -> {
                    // Delete the temp file if user cancels
                    new File(filePath).delete();
                })
                .show();
    }

    /**
     * Saves photo metadata to the database.
     */
    private void savePhoto(String filePath, String caption, String category) {
        String today = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                .format(new Date());
        SitePhoto photo = new SitePhoto(filePath, caption, today, category);

        executor.execute(() -> {
            database.sitePhotoDao().insertPhoto(photo);
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Photo saved!", Toast.LENGTH_SHORT).show();
                    loadPhotos();
                });
            }
        });
    }

    /**
     * Loads all photos from the database and updates the grid.
     */
    private void loadPhotos() {
        executor.execute(() -> {
            List<SitePhoto> photos = database.sitePhotoDao().getAllPhotos();
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    photoList.clear();
                    photoList.addAll(photos);
                    photoAdapter.notifyDataSetChanged();

                    if (photos.isEmpty()) {
                        tvEmptyState.setVisibility(View.VISIBLE);
                        recyclerPhotos.setVisibility(View.GONE);
                        tvPhotoCount.setText("No photos yet");
                    } else {
                        tvEmptyState.setVisibility(View.GONE);
                        recyclerPhotos.setVisibility(View.VISIBLE);
                        tvPhotoCount.setText(photos.size() + " photos");
                    }
                });
            }
        });
    }

    /**
     * Long press on a photo shows delete option.
     */
    private void onPhotoLongClick(SitePhoto photo) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Photo")
                .setMessage("Are you sure you want to delete this photo?")
                .setPositiveButton("Delete", (dialog, which) -> deletePhoto(photo))
                .setNegativeButton("Cancel", null)
                .show();
    }

    /**
     * Deletes a photo from the database and device storage.
     */
    private void deletePhoto(SitePhoto photo) {
        executor.execute(() -> {
            database.sitePhotoDao().deletePhoto(photo);
            // Also delete the actual file
            File file = new File(photo.getFilePath());
            if (file.exists()) file.delete();

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Photo deleted", Toast.LENGTH_SHORT).show();
                    loadPhotos();
                });
            }
        });
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
