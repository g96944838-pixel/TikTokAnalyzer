package com.example.tiktokanalyzer;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private EditText username1Input;
    private EditText username2Input;
    private Button analyzeButton;
    private ProgressBar progressBar;
    private TextView statusText;
    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username1Input = findViewById(R.id.username1);
        username2Input = findViewById(R.id.username2);
        analyzeButton = findViewById(R.id.analyzeButton);
        progressBar = findViewById(R.id.progressBar);
        statusText = findViewById(R.id.statusText);

        executorService = Executors.newSingleThreadExecutor();

        analyzeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username1 = username1Input.getText().toString().trim();
                String username2 = username2Input.getText().toString().trim();

                if (username1.isEmpty() || username2.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                        "Введите оба никнейма", Toast.LENGTH_SHORT).show();
                    return;
                }

                startAnalysis(username1, username2);
            }
        });
    }

    private void startAnalysis(String username1, String username2) {
        progressBar.setVisibility(View.VISIBLE);
        analyzeButton.setEnabled(false);
        statusText.setText("Анализ профилей...");

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    TikTokAnalyzer analyzer = new TikTokAnalyzer();
                    AnalysisResult result = analyzer.analyzeProfiles(username1, username2);

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            progressBar.setVisibility(View.GONE);
                            analyzeButton.setEnabled(true);
                            statusText.setText("Анализ завершен!");

                            if (result.isSuccess()) {
                                HTMLReportGenerator.generateReport(MainActivity.this, result);
                                Toast.makeText(MainActivity.this,
                                    "Отчет создан", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(MainActivity.this,
                                    "Ошибка: " + result.getErrorMessage(),
                                    Toast.LENGTH_LONG).show();
                            }
                        }
                    });
                } catch (Exception e) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            progressBar.setVisibility(View.GONE);
                            analyzeButton.setEnabled(true);
                            statusText.setText("Ошибка анализа");
                            Toast.makeText(MainActivity.this,
                                "Ошибка: " + e.getMessage(),
                                Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executorService != null) {
            executorService.shutdown();
        }
    }
}
