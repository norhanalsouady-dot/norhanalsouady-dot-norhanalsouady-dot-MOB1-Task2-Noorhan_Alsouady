package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import com.google.android.material.materialswitch.MaterialSwitch;

import java.text.NumberFormat;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText billAmountInput;
    private TextInputEditText tipPercentageInput;
    private MaterialSwitch roundUpSwitch;
    private TextView tipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            int paddingPx = (int) (32 * getResources().getDisplayMetrics().density);
            v.setPadding(
                    systemBars.left + paddingPx,
                    systemBars.top + paddingPx,
                    systemBars.right + paddingPx,
                    systemBars.bottom + paddingPx
            );
            return insets;
        });

        billAmountInput = findViewById(R.id.bill_amount_input);
        tipPercentageInput = findViewById(R.id.tip_percentage_input);
        roundUpSwitch = findViewById(R.id.round_up_switch);
        tipResult = findViewById(R.id.tip_result);

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        billAmountInput.addTextChangedListener(textWatcher);
        tipPercentageInput.addTextChangedListener(textWatcher);

        roundUpSwitch.setOnCheckedChangeListener((CompoundButton buttonView, boolean isChecked) -> calculateTip());
    }

    private void calculateTip() {
        String billStr = billAmountInput.getText() != null ? billAmountInput.getText().toString() : "";
        String percentStr = tipPercentageInput.getText() != null ? tipPercentageInput.getText().toString() : "";

        if (billStr.isEmpty() || percentStr.isEmpty()) {
            tipResult.setText(getString(R.string.tip_amount_default));
            return;
        }

        double billAmount = Double.parseDouble(billStr);
        double tipPercent = Double.parseDouble(percentStr);

        double tip = (tipPercent / 100.0) * billAmount;
        if (roundUpSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        String formattedTip = NumberFormat.getCurrencyInstance().format(tip);
        tipResult.setText("Tip Amount: " + formattedTip);
    }
}