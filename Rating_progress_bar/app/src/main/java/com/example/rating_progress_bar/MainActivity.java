package com.example.rating_progress_bar;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private RatingBar ratingBar;
    private TextView tvRatingDesc;
    private EditText etComment;
    private ProgressBar progressBar;
    private TextView tvProgressLabel;
    private Button btnSubmit;

    private int progressStatus = 0;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Views
        ratingBar = findViewById(R.id.ratingBar);
        tvRatingDesc = findViewById(R.id.tvRatingDesc);
        etComment = findViewById(R.id.etComment);
        progressBar = findViewById(R.id.progressBar);
        tvProgressLabel = findViewById(R.id.tvProgressLabel);
        btnSubmit = findViewById(R.id.btnSubmit);

        // RatingBar Event Handler - Dynamic description based on stars
        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                updateRatingDescription(rating);
            }
        });

        // Button Event Handler - Submit Review
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ratingBar.getRating() == 0) {
                    Toast.makeText(MainActivity.this, "Please select a rating star", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                startReviewSubmission();
            }
        });
    }

    private void updateRatingDescription(float rating) {
        if (rating <= 1) tvRatingDesc.setText("Poor 😞");
        else if (rating <= 2) tvRatingDesc.setText("Fair 😐");
        else if (rating <= 3) tvRatingDesc.setText("Good 🙂");
        else if (rating <= 4) tvRatingDesc.setText("Very Good 😊");
        else tvRatingDesc.setText("Excellent! 🤩");
    }

    private void startReviewSubmission() {
        // Prepare UI for submission simulation
        btnSubmit.setEnabled(false);
        etComment.setEnabled(false);
        ratingBar.setIsIndicator(true); // Disable rating changes during submission
        
        progressBar.setVisibility(View.VISIBLE);
        tvProgressLabel.setVisibility(View.VISIBLE);
        progressBar.setProgress(0);
        progressStatus = 0;

        // Simulate network request to send review
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (progressStatus < 100) {
                    progressStatus += 10;
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            progressBar.setProgress(progressStatus);
                            tvProgressLabel.setText("Sending your review... " + progressStatus + "%");
                        }
                    });
                    try {
                        Thread.sleep(150); // Simulate network latency
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                
                // Final update on UI thread
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(MainActivity.this, "Review submitted! Thank you for your feedback.", Toast.LENGTH_LONG).show();
                        resetForm();
                    }
                });
            }
        }).start();
    }

    private void resetForm() {
        btnSubmit.setEnabled(true);
        etComment.setEnabled(true);
        etComment.setText("");
        ratingBar.setIsIndicator(false);
        ratingBar.setRating(0);
        tvRatingDesc.setText("Tap a star to rate");
        progressBar.setVisibility(View.GONE);
        tvProgressLabel.setVisibility(View.GONE);
    }
}
