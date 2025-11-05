package com.example.activity34;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText usernameEditText, passwordEditText;
    private ArrayList<Account> accounts = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        accounts.add(new Account("Jeff", "12345"));
        accounts.add(new Account("Joan", "567890"));
        accounts.add(new Account("Chan", "ASDFGH"));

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
        userLabel.setTextSize(12);
        userLabel.setTextColor(Color.parseColor("#666666"));
        addViewWithMargin(layout, userLabel, 0, 8);

        usernameEditText = new AppCompatEditText(this);
        usernameEditText.setHint("Jeff");
        usernameEditText.setPadding(dp(12), dp(12), dp(12), dp(12));
        addViewWithMargin(layout, usernameEditText, 0, 20);

        AppCompatTextView passLabel = new AppCompatTextView(this);
        passLabel.setText("PASSWORD");
        passLabel.setTextSize(12);
        passLabel.setTextColor(Color.parseColor("#666666"));
        addViewWithMargin(layout, passLabel, 0, 8);

        passwordEditText = new AppCompatEditText(this);
        passwordEditText.setHint("••••");
        passwordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        passwordEditText.setPadding(dp(12), dp(12), dp(12), dp(12));
        addViewWithMargin(layout, passwordEditText, 0, 30);

        AppCompatButton loginBtn = new AppCompatButton(this);
        loginBtn.setText("LOGIN");
        loginBtn.setTextColor(Color.WHITE);
        loginBtn.setBackgroundColor(Color.parseColor("#4CAF50"));
        loginBtn.setAllCaps(true);
        addViewWithMargin(layout, loginBtn, 0, 20);

        loginBtn.setOnClickListener(v -> {
            String user = usernameEditText.getText().toString().trim();
            String pass = passwordEditText.getText().toString().trim();

            boolean found = false;
            for (Account acc : accounts) {
                if (acc.username.equals(user) && acc.password.equals(pass)) {
                    found = true;
                    break;
                }
            }

            if (found) {
                Toast.makeText(this, "Logged in Successfully", Toast.LENGTH_SHORT).show();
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
        registerText.setTextSize(12);
        registerText.setTextColor(Color.parseColor("#2196F3"));
        layout.addView(registerText);

        registerText.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Register")
                    .setMessage("You will be redirected to the registration screen")
                    .setPositiveButton("OK", (d, w) -> {
                        Intent intent = new Intent(this, RegistrationActivity.class);
                        startActivity(intent);
                    })
                    .setNegativeButton("Cancel", null)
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

    private int dp(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }

    class Account {
        String username, password;
        Account(String u, String p) {
            username = u;
            password = p;
        }
    }
}