package com.gogomobilenew2.customernew1;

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
import android.content.Intent;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTime, editTextCycles;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTime = findViewById(R.id.editTextTime);
        editTextCycles = findViewById(R.id.editTextCycles);
        btnCalculate = findViewById(R.id.btnCalculateWavePeriod);
        btnCopy = findViewById(R.id.btnCopyWavePeriod);
        btnShare = findViewById(R.id.btnShareWavePeriod);
        btnReset = findViewById(R.id.btnResetWavePeriod);
        resultCard = findViewById(R.id.resultCardWavePeriodX);
        textResult = findViewById(R.id.textWavePeriodResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateWavePeriod());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateWavePeriod() {
        String timeStr = editTextTime.getText().toString().trim();
        String cyclesStr = editTextCycles.getText().toString().trim();

        if (timeStr.isEmpty() || cyclesStr.isEmpty()) {
            Toast.makeText(this, "Enter time and cycles.", Toast.LENGTH_SHORT).show();
            return;
        }

        double time, cycles;
        try {
            time = Double.parseDouble(timeStr.replaceAll("[^0-9.\\-]", ""));
            cycles = Double.parseDouble(cyclesStr.replaceAll("[^0-9.\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (cycles == 0) {
            Toast.makeText(this, "Cycles cannot be zero.", Toast.LENGTH_SHORT).show();
            return;
        }

        double period = time / cycles;
        DecimalFormat df = new DecimalFormat("#.######");
        resultText = "Period = " + df.format(period);
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("WavePeriodX Result", resultText);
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
        editTextTime.setText("");
        editTextCycles.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}