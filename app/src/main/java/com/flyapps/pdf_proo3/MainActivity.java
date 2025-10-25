package com.flyapps.pdf_proo3;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    private EditText inputGoal, inputCurrent;
    private AppCompatButton btnShowProgress, btnResetProBar;
    private CardView progressCardProBar;
    private ProgressBar progressBar;
    private TextView textProgressPercent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputGoal = findViewById(R.id.inputGoal);
        inputCurrent = findViewById(R.id.inputCurrent);
        btnShowProgress = findViewById(R.id.btnShowProgress);
        btnResetProBar = findViewById(R.id.btnResetProBar);
        progressCardProBar = findViewById(R.id.progressCardProBar);
        progressBar = findViewById(R.id.progressBar);
        textProgressPercent = findViewById(R.id.textProgressPercent);

        btnShowProgress.setOnClickListener(v -> showProgress());
        btnResetProBar.setOnClickListener(v -> resetAll());
    }

    private void showProgress() {
        String goalStr = inputGoal.getText().toString().trim();
        String currentStr = inputCurrent.getText().toString().trim();

        if (TextUtils.isEmpty(goalStr) || TextUtils.isEmpty(currentStr)) {
            inputGoal.setError(TextUtils.isEmpty(goalStr) ? "Required" : null);
            inputCurrent.setError(TextUtils.isEmpty(currentStr) ? "Required" : null);
            return;
        }

        double goal = Double.parseDouble(goalStr);
        double current = Double.parseDouble(currentStr);

        if (goal <= 0) {
            inputGoal.setError("Goal must be greater than 0");
            return;
        }
        if (current < 0) {
            inputCurrent.setError("Current cannot be negative");
            return;
        }

        double percent = Math.min(100.0, (current / goal) * 100.0);
        int percentInt = (int) percent;

        textProgressPercent.setText(String.format("%.1f%%", percent));
        progressBar.setProgress(percentInt);
        progressCardProBar.setVisibility(View.VISIBLE);
    }

    private void resetAll() {
        inputGoal.setText("");
        inputCurrent.setText("");
        progressCardProBar.setVisibility(View.GONE);
        progressBar.setProgress(0);
        textProgressPercent.setText("0%");
        inputGoal.setError(null);
        inputCurrent.setError(null);
    }
}