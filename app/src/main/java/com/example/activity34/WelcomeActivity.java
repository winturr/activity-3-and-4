package com.example.activity34;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String firstName = getIntent().getStringExtra("FIRST_NAME");
        String lastName = getIntent().getStringExtra("LAST_NAME");
        String photoPath = getIntent().getStringExtra("PHOTO_PATH");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(dp(24), dp(24), dp(24), dp(24));
        layout.setBackgroundColor(Color.WHITE);

        AppCompatTextView welcomeText = new AppCompatTextView(this);
        welcomeText.setText("Welcome");
        welcomeText.setTextSize(18);
        welcomeText.setTextColor(Color.parseColor("#666666"));
        welcomeText.setGravity(Gravity.CENTER);
        welcomeText.setTypeface(null, Typeface.NORMAL);
        addViewWithMargin(layout, welcomeText, 40, 8);

        AppCompatTextView nameText = new AppCompatTextView(this);
        nameText.setText(firstName + " " + lastName + "!");
        nameText.setTextSize(24);
        nameText.setTextColor(Color.BLACK);
        nameText.setGravity(Gravity.CENTER);
        nameText.setTypeface(null, Typeface.BOLD);
        addViewWithMargin(layout, nameText, 0, 40);

        ImageView photoImageView = new ImageView(this);
        LinearLayout.LayoutParams imageParams = new LinearLayout.LayoutParams(
                dp(300), dp(300));
        imageParams.gravity = Gravity.CENTER;
        photoImageView.setLayoutParams(imageParams);
        photoImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        photoImageView.setBackgroundColor(Color.parseColor("#F0F0F0"));

        if (photoPath != null) {
            Bitmap bitmap = BitmapFactory.decodeFile(photoPath);
            if (bitmap != null) {
                photoImageView.setImageBitmap(bitmap);
            }
        }

        layout.addView(photoImageView);

        setContentView(layout);
    }

    private void addViewWithMargin(LinearLayout parent, android.view.View view, int topMargin, int bottomMargin) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(topMargin);
        params.bottomMargin = dp(bottomMargin);
        view.setLayoutParams(params);
        parent.addView(view);
    }

    private int dp(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}

