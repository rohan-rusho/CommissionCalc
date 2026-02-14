package com.mehdin998s990.hikaya;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSales, editTextCommission;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textCommissionCalcResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSales = findViewById(R.id.editTextSales);
        editTextCommission = findViewById(R.id.editTextCommission);
        btnCalculate = findViewById(R.id.btnCalculateCommissionCalc);
        btnCopy = findViewById(R.id.btnCopyCommissionCalc);
        btnShare = findViewById(R.id.btnShareCommissionCalc);
        btnReset = findViewById(R.id.btnResetCommissionCalc);
        resultCard = findViewById(R.id.resultCardCommissionCalc);
        textCommissionCalcResult = findViewById(R.id.textCommissionCalcResult);

        resultCard.setVisibility(View.VISIBLE);
        textCommissionCalcResult.setText("Commission amount will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCommissionCalc();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateCommissionCalc() {
        String salesStr = editTextSales.getText().toString().trim();
        String commStr = editTextCommission.getText().toString().trim();

        if (salesStr.isEmpty() || commStr.isEmpty()) {
            Toast.makeText(this, "Enter sales and commission percent.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double sales = Double.parseDouble(salesStr);
            double commission = Double.parseDouble(commStr);

            if (sales < 0 || commission < 0 || commission > 100) {
                resultText = "Sales and commission must be ≥ 0, commission ≤ 100.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double amount = sales * (commission / 100.0);
                resultText = "Commission Amount: " + String.format("%.2f", amount);
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textCommissionCalcResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textCommissionCalcResult.setText("Commission amount will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("CommissionCalc Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextSales.setText("");
        editTextCommission.setText("");
        resultText = "";
        textCommissionCalcResult.setText("Commission amount will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}