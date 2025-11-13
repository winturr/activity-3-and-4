package com.example.activity34;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText usernameEditText, passwordEditText;
    public static ArrayList<Account> accounts = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (accounts.isEmpty()) {
            accounts.add(new Account("Jeff", "12345", "Jeff", "Smith", null));
            accounts.add(new Account("Joan", "567890", "Joan", "Doe", null));
            accounts.add(new Account("Chan", "ASDFGH", "Chan", "Lee", null));
        }

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(dp(24), dp(24), dp(24), dp(24));
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.WHITE);

        AppCompatTextView title = new AppCompatTextView(this);
        title.setText("SIMPLE LOGIN APP");
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(Color.BLACK);
        addViewWithMargin(layout, title, 0, 40);

        AppCompatTextView userLabel = new AppCompatTextView(this);
        userLabel.setText("USERNAME");
        userLabel.setTextSize(14);
        userLabel.setTextColor(Color.parseColor("#333333"));
        userLabel.setTypeface(null, Typeface.BOLD);
        addViewWithMargin(layout, userLabel, 0, 8);

        usernameEditText = new AppCompatEditText(this);
        usernameEditText.setHint("Enter username...");
        usernameEditText.setTextColor(Color.BLACK);
        usernameEditText.setHintTextColor(Color.parseColor("#999999"));
        usernameEditText.setTextSize(16);
        usernameEditText.setPadding(dp(12), dp(12), dp(12), dp(12));
        usernameEditText.setBackground(createBorderDrawable());
        addViewWithMargin(layout, usernameEditText, 0, 20);

        AppCompatTextView passLabel = new AppCompatTextView(this);
        passLabel.setText("PASSWORD");
        passLabel.setTextSize(14);
        passLabel.setTextColor(Color.parseColor("#333333"));
        passLabel.setTypeface(null, Typeface.BOLD);
        addViewWithMargin(layout, passLabel, 0, 8);

        passwordEditText = new AppCompatEditText(this);
        passwordEditText.setHint("••••••");
        passwordEditText.setTextColor(Color.BLACK);
        passwordEditText.setHintTextColor(Color.parseColor("#999999"));
        passwordEditText.setTextSize(16);
        passwordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        passwordEditText.setPadding(dp(12), dp(12), dp(12), dp(12));
        passwordEditText.setBackground(createBorderDrawable());
        addViewWithMargin(layout, passwordEditText, 0, 30);

        AppCompatButton loginBtn = new AppCompatButton(this);
        loginBtn.setText("LOGIN");
        loginBtn.setTextColor(Color.WHITE);
        loginBtn.setBackgroundColor(Color.parseColor("#4CAF50"));
        loginBtn.setPadding(dp(16), dp(12), dp(16), dp(12));
        loginBtn.setAllCaps(true);
        addViewWithMargin(layout, loginBtn, 0, 20);

        loginBtn.setOnClickListener(v -> {
            String user = usernameEditText.getText().toString().trim();
            String pass = passwordEditText.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                new AlertDialog.Builder(this)
                        .setTitle("ATTENTION!")
                        .setMessage("All fields are required!")
                        .setPositiveButton("OK", null)
                        .show();
                return;
            }

            Account foundAccount = null;
            for (Account acc : accounts) {
                if (acc.username.equals(user) && acc.password.equals(pass)) {
                    foundAccount = acc;
                    break;
                }
            }

            if (foundAccount != null) {
                Intent intent = new Intent(this, WelcomeActivity.class);
                intent.putExtra("FIRST_NAME", foundAccount.firstName);
                intent.putExtra("LAST_NAME", foundAccount.lastName);
                intent.putExtra("PHOTO_PATH", foundAccount.photoPath);
                startActivity(intent);
            } else {
                new AlertDialog.Builder(this)
                        .setTitle("Login Failed")
                        .setMessage("The Username or Password is incorrect.")
                        .setPositiveButton("OK", null)
                        .show();
            }
        });

        AppCompatTextView registerText = new AppCompatTextView(this);
        registerText.setText("Not yet registered? Click Here");
        registerText.setTextSize(14);
        registerText.setTextColor(Color.parseColor("#2196F3"));
        registerText.setTypeface(null, Typeface.BOLD);
        registerText.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams registerParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        registerParams.topMargin = dp(16);
        registerParams.gravity = Gravity.CENTER_HORIZONTAL;
        registerText.setLayoutParams(registerParams);
        layout.addView(registerText);

        registerText.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Register")
                    .setMessage("You will be redirected to the registration screen")
                    .setPositiveButton("OK", (d, w) -> {
                        Intent intent = new Intent(this, RegistrationActivity.class);
                        startActivity(intent);
                    })
                    .show();
        });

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

    private android.graphics.drawable.GradientDrawable createBorderDrawable() {
        android.graphics.drawable.GradientDrawable drawable = new android.graphics.drawable.GradientDrawable();
        drawable.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
        drawable.setColor(Color.WHITE);
        drawable.setStroke(dp(1), Color.parseColor("#CCCCCC"));
        drawable.setCornerRadius(dp(4));
        return drawable;
    }

    private int dp(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }

    static class Account {
        String username, password, firstName, lastName, photoPath;
        Account(String u, String p, String fn, String ln, String photo) {
            username = u;
            password = p;
            firstName = fn;
            lastName = ln;
            photoPath = photo;
        }
    }
}