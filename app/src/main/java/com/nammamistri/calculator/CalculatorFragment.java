package com.nammamistri.calculator;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.nammamistri.R;
import android.widget.TextView;

/**
 * CalculatorFragment - Material quantity estimator.
 *
 * The user enters Length, Width, and Height of a construction area.
 * The app calculates:
 *   - Volume (cubic meters)
 *   - Number of bricks needed
 *   - Cement bags required
 *   - Sand quantity (cubic meters)
 *
 * Formulas used:
 *   Volume  = Length × Width × Height
 *   Bricks  = Volume × 500
 *   Cement  = Volume × 0.3 bags
 *   Sand    = Volume × 0.5 cubic meters
 */
public class CalculatorFragment extends Fragment {

    // TextInputLayouts for showing Material error messages
    private TextInputLayout tilLength, tilWidth, tilHeight;

    // Actual EditText fields inside the layouts
    private TextInputEditText etLength, etWidth, etHeight;

    // Result display views
    private TextView tvVolume, tvBricks, tvCement, tvSand;

    // Card that shows results (hidden until calculation is done)
    private CardView cardResults;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Inflate the calculator layout
        View view = inflater.inflate(R.layout.fragment_calculator, container, false);

        // Initialize TextInputLayouts (for error display)
        tilLength = view.findViewById(R.id.til_length);
        tilWidth  = view.findViewById(R.id.til_width);
        tilHeight = view.findViewById(R.id.til_height);

        // Initialize input EditTexts
        etLength = view.findViewById(R.id.et_length);
        etWidth  = view.findViewById(R.id.et_width);
        etHeight = view.findViewById(R.id.et_height);

        // Initialize result text views
        tvVolume  = view.findViewById(R.id.tv_volume);
        tvBricks  = view.findViewById(R.id.tv_bricks);
        tvCement  = view.findViewById(R.id.tv_cement);
        tvSand    = view.findViewById(R.id.tv_sand);

        // Results card (shown after calculation)
        cardResults = view.findViewById(R.id.card_results);

        // Calculate button
        Button btnCalculate = view.findViewById(R.id.btn_calculate);
        btnCalculate.setOnClickListener(v -> calculateMaterials());

        // Clear/Reset button
        Button btnClear = view.findViewById(R.id.btn_clear);
        btnClear.setOnClickListener(v -> clearFields());

        return view;
    }

    /**
     * Reads input values, validates them, and performs material calculations.
     * Shows results in the result card.
     */
    private void calculateMaterials() {
        // Clear previous errors
        tilLength.setError(null);
        tilWidth.setError(null);
        tilHeight.setError(null);

        // Read input values as strings
        String lengthStr = etLength.getText() != null ? etLength.getText().toString().trim() : "";
        String widthStr  = etWidth.getText()  != null ? etWidth.getText().toString().trim()  : "";
        String heightStr = etHeight.getText() != null ? etHeight.getText().toString().trim() : "";

        // --- Input Validation ---
        if (TextUtils.isEmpty(lengthStr)) {
            tilLength.setError("Please enter length");
            etLength.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(widthStr)) {
            tilWidth.setError("Please enter width");
            etWidth.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(heightStr)) {
            tilHeight.setError("Please enter height");
            etHeight.requestFocus();
            return;
        }

        // Parse to double
        double length, width, height;
        try {
            length = Double.parseDouble(lengthStr);
            width  = Double.parseDouble(widthStr);
            height = Double.parseDouble(heightStr);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Please enter valid numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        // Values must be positive
        if (length <= 0) { tilLength.setError("Must be greater than 0"); return; }
        if (width  <= 0) { tilWidth.setError("Must be greater than 0");  return; }
        if (height <= 0) { tilHeight.setError("Must be greater than 0"); return; }

        // --- Calculations ---
        // Volume in cubic meters
        double volume = length * width * height;

        // Number of bricks (approx 500 bricks per cubic meter of wall)
        long bricks = Math.round(volume * 500);

        // Cement bags (approx 0.3 bags per cubic meter)
        double cement = volume * 0.3;

        // Sand in cubic meters (approx 0.5 cubic meters per cubic meter)
        double sand = volume * 0.5;

        // --- Display Results ---
        tvVolume.setText(String.format("%.2f cubic meters", volume));
        tvBricks.setText(String.format("%d bricks", bricks));
        tvCement.setText(String.format("%.1f bags", cement));
        tvSand.setText(String.format("%.2f cubic meters", sand));

        // Show the results card
        cardResults.setVisibility(View.VISIBLE);
    }

    /**
     * Clears all input fields and hides the results card.
     */
    private void clearFields() {
        etLength.setText("");
        etWidth.setText("");
        etHeight.setText("");
        tilLength.setError(null);
        tilWidth.setError(null);
        tilHeight.setError(null);
        cardResults.setVisibility(View.GONE);
        etLength.requestFocus();
    }
}
