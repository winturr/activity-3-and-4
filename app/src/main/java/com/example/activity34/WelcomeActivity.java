package com.example.activity34;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String firstName = getIntent().getStringExtra("FIRST_NAME");
        String lastName = getIntent().getStringExtra("LAST_NAME");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.WHITE);
        layout.setPadding(dp(24), dp(24), dp(24), dp(24));

        AppCompatTextView welcomeText = new AppCompatTextView(this);
        welcomeText.setText("WELCOME\n" + firstName + " " + lastName + "!");
        welcomeText.setTextSize(28);
        welcomeText.setTypeface(null, Typeface.BOLD);
        welcomeText.setTextColor(Color.BLACK);
        welcomeText.setGravity(Gravity.CENTER);
        layout.addView(welcomeText);

        AppCompatTextView successText = new AppCompatTextView(this);
        successText.setText("✓ This has been successfully registered.");
        successText.setTextSize(14);
        successText.setTextColor(Color.parseColor("#4CAF50"));
        successText.setGravity(Gravity.CENTER);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(32);
        successText.setLayoutParams(params);
        layout.addView(successText);

        setContentView(layout);
    }

    private int dp(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}