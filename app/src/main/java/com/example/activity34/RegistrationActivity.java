package com.example.activity34;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.Calendar;

public class RegistrationActivity extends AppCompatActivity {

    private AppCompatEditText username, password, confirmPass, firstName, lastName, email, address, contact;
    private AppCompatEditText answer1, answer2, answer3;
    private AppCompatTextView dateText;
    private RadioGroup genderGroup;
    private Spinner spinner1, spinner2, spinner3;
    private ArrayList<AppCompatCheckBox> hobbiesCheckBoxes = new ArrayList<>();
    private String selectedDate = "";
    private String[] questions = {"What is your pet's name?", "What is your mother's maiden name?",
            "What is your favorite color?", "What city were you born in?",
            "What is your favorite food?"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.WHITE);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(dp(24), dp(24), dp(24), dp(24));

        AppCompatTextView title = new AppCompatTextView(this);
        title.setText("REGISTRATION PAGE");
        title.setTextSize(22);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(Color.BLACK);
        title.setGravity(Gravity.CENTER);
        addViewWithMargin(layout, title, 0, 24);

        addLabel(layout, "Username");
        username = addEditText(layout, false);

        addLabel(layout, "Password");
        password = addEditText(layout, true);

        addLabel(layout, "Confirm Password");
        confirmPass = addEditText(layout, true);

        addLabel(layout, "First Name");
        firstName = addEditText(layout, false);

        addLabel(layout, "Last Name");
        lastName = addEditText(layout, false);

        addLabel(layout, "Email Address");
        email = addEmailEditText(layout);

        addLabel(layout, "Date of Birth (Click to Select)");
        dateText = new AppCompatTextView(this);
        dateText.setHint("Select Date");
        dateText.setPadding(dp(12), dp(12), dp(12), dp(12));
        dateText.setBackgroundResource(android.R.drawable.edit_text);
        dateText.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) -> {
                selectedDate = (m + 1) + "/" + d + "/" + y;
                dateText.setText(selectedDate);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });
        addViewWithMargin(layout, dateText, 0, 16);

        addLabel(layout, "Gender");
        genderGroup = new RadioGroup(this);
        genderGroup.setOrientation(RadioGroup.HORIZONTAL);

        AppCompatRadioButton male = new AppCompatRadioButton(this);
        male.setText("Male");
        male.setPadding(0, 0, dp(16), 0);
        genderGroup.addView(male);

        AppCompatRadioButton female = new AppCompatRadioButton(this);
        female.setText("Female");
        female.setPadding(0, 0, dp(16), 0);
        genderGroup.addView(female);

        AppCompatRadioButton other = new AppCompatRadioButton(this);
        other.setText("Other");
        genderGroup.addView(other);

        addViewWithMargin(layout, genderGroup, 0, 16);

        addLabel(layout, "Address");
        address = addEditText(layout, false);

        addLabel(layout, "Contact Number");
        contact = addPhoneEditText(layout);

        AppCompatTextView hobbiesLabel = new AppCompatTextView(this);
        hobbiesLabel.setText("Hobbies");
        hobbiesLabel.setTextSize(14);
        hobbiesLabel.setTypeface(null, Typeface.BOLD);
        addViewWithMargin(layout, hobbiesLabel, 0, 8);

        String[] hobbies = {"Reading", "Dancing", "Cooking", "Gaming", "Sports",
                "Music", "Painting", "Traveling", "Photography", "Writing"};
        for (String h : hobbies) {
            AppCompatCheckBox cb = new AppCompatCheckBox(this);
            cb.setText(h);
            layout.addView(cb);
            hobbiesCheckBoxes.add(cb);
        }

        addSpacer(layout, 16);

        AppCompatTextView securityLabel = new AppCompatTextView(this);
        securityLabel.setText("3 Security Questions");
        securityLabel.setTextSize(14);
        securityLabel.setTypeface(null, Typeface.BOLD);
        addViewWithMargin(layout, securityLabel, 0, 12);

        addLabel(layout, "Security Question 1");
        spinner1 = addSpinner(layout);
        spinner1.setSelection(0);

        addLabel(layout, "Answer 1");
        answer1 = addEditText(layout, false);

        addLabel(layout, "Security Question 2");
        spinner2 = addSpinner(layout);
        spinner2.setSelection(1);

        addLabel(layout, "Answer 2");
        answer2 = addEditText(layout, false);

        addLabel(layout, "Security Question 3");
        spinner3 = addSpinner(layout);
        spinner3.setSelection(2);

        addLabel(layout, "Answer 3");
        answer3 = addEditText(layout, false);

        AppCompatButton registerBtn = new AppCompatButton(this);
        registerBtn.setText("REGISTER");
        registerBtn.setTextColor(Color.WHITE);
        registerBtn.setBackgroundColor(Color.parseColor("#4CAF50"));
        registerBtn.setAllCaps(true);
        addViewWithMargin(layout, registerBtn, 24, 0);

        registerBtn.setOnClickListener(v -> validate());

        scroll.addView(layout);
        setContentView(scroll);
    }

    private void addLabel(LinearLayout parent, String text) {
        AppCompatTextView label = new AppCompatTextView(this);
        label.setText(text);
        label.setTextSize(14);
        addViewWithMargin(parent, label, 0, 4);
    }

    private AppCompatEditText addEditText(LinearLayout parent, boolean isPassword) {
        AppCompatEditText editText = new AppCompatEditText(this);
        if (isPassword) {
            editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        }
        editText.setPadding(dp(12), dp(12), dp(12), dp(12));
        addViewWithMargin(parent, editText, 0, 16);
        return editText;
    }

    private AppCompatEditText addEmailEditText(LinearLayout parent) {
        AppCompatEditText editText = new AppCompatEditText(this);
        editText.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        editText.setPadding(dp(12), dp(12), dp(12), dp(12));
        addViewWithMargin(parent, editText, 0, 16);
        return editText;
    }

    private AppCompatEditText addPhoneEditText(LinearLayout parent) {
        AppCompatEditText editText = new AppCompatEditText(this);
        editText.setInputType(InputType.TYPE_CLASS_PHONE);
        editText.setPadding(dp(12), dp(12), dp(12), dp(12));
        addViewWithMargin(parent, editText, 0, 16);
        return editText;
    }

    private Spinner addSpinner(LinearLayout parent) {
        Spinner spinner = new Spinner(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, questions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setPadding(dp(8), dp(8), dp(8), dp(8));
        addViewWithMargin(parent, spinner, 0, 12);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> p, View v, int pos, long id) {
                int p1 = spinner1.getSelectedItemPosition();
                int p2 = spinner2.getSelectedItemPosition();
                int p3 = spinner3.getSelectedItemPosition();

                if (p1 == p2 || p1 == p3 || p2 == p3) {
                    new AlertDialog.Builder(RegistrationActivity.this)
                            .setTitle("Error")
                            .setMessage("Please select different security questions for each field.")
                            .setPositiveButton("OK", null)
                            .show();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        return spinner;
    }

    private void addSpacer(LinearLayout parent, int height) {
        View spacer = new View(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(height)
        );
        spacer.setLayoutParams(params);
        parent.addView(spacer);
    }

    private void addViewWithMargin(LinearLayout parent, View view, int topMargin, int bottomMargin) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(topMargin);
        params.bottomMargin = dp(bottomMargin);
        view.setLayoutParams(params);
        parent.addView(view);
    }

    private String getSelectedHobbies() {
        ArrayList<String> selected = new ArrayList<>();
        for (AppCompatCheckBox cb : hobbiesCheckBoxes) {
            if (cb.isChecked()) {
                selected.add(cb.getText().toString());
            }
        }
        if (selected.isEmpty()) {
            return "None selected";
        }
        return String.join(", ", selected);
    }

    private String getSelectedGender() {
        int selectedId = genderGroup.getCheckedRadioButtonId();
        if (selectedId == -1) return "";
        AppCompatRadioButton selectedButton = findViewById(selectedId);
        return selectedButton.getText().toString();
    }

    private void validate() {
        if (username.getText().toString().trim().isEmpty() ||
                password.getText().toString().trim().isEmpty() ||
                confirmPass.getText().toString().trim().isEmpty() ||
                firstName.getText().toString().trim().isEmpty() ||
                lastName.getText().toString().trim().isEmpty() ||
                email.getText().toString().trim().isEmpty() ||
                selectedDate.isEmpty() ||
                address.getText().toString().trim().isEmpty() ||
                contact.getText().toString().trim().isEmpty() ||
                answer1.getText().toString().trim().isEmpty() ||
                answer2.getText().toString().trim().isEmpty() ||
                answer3.getText().toString().trim().isEmpty()) {
            showAlert("Error", "All fields are required.");
            return;
        }

        if (!password.getText().toString().equals(confirmPass.getText().toString())) {
            showAlert("Password Mismatch", "Password and Confirm Password do not match.");
            return;
        }

        if (genderGroup.getCheckedRadioButtonId() == -1) {
            showAlert("Error", "Please select a gender.");
            return;
        }

        int p1 = spinner1.getSelectedItemPosition();
        int p2 = spinner2.getSelectedItemPosition();
        int p3 = spinner3.getSelectedItemPosition();

        if (p1 == p2 || p1 == p3 || p2 == p3) {
            showAlert("Error", "Please select different security questions.");
            return;
        }

        String fn = firstName.getText().toString().trim();
        String ln = lastName.getText().toString().trim();

        // Show Toast
        Toast.makeText(this, "Registration was successful!", Toast.LENGTH_SHORT).show();

        // Create scrollable dialog content with account details
        ScrollView dialogScroll = new ScrollView(this);
        LinearLayout dialogLayout = new LinearLayout(this);
        dialogLayout.setOrientation(LinearLayout.VERTICAL);
        dialogLayout.setPadding(dp(24), dp(16), dp(24), dp(16));

        // Add all account details
        addDialogDetail(dialogLayout, "USERNAME:", username.getText().toString().trim());
        addDialogDetail(dialogLayout, "PASSWORD:", password.getText().toString().trim());
        addDialogDetail(dialogLayout, "FIRST NAME:", fn);
        addDialogDetail(dialogLayout, "LAST NAME:", ln);
        addDialogDetail(dialogLayout, "EMAIL:", email.getText().toString().trim());
        addDialogDetail(dialogLayout, "DATE OF BIRTH:", selectedDate);
        addDialogDetail(dialogLayout, "GENDER:", getSelectedGender());
        addDialogDetail(dialogLayout, "ADDRESS:", address.getText().toString().trim());
        addDialogDetail(dialogLayout, "CONTACT NUMBER:", contact.getText().toString().trim());
        addDialogDetail(dialogLayout, "HOBBIES:", getSelectedHobbies());

        // Security Questions Section
        AppCompatTextView secHeader = new AppCompatTextView(this);
        secHeader.setText("SECURITY QUESTIONS");
        secHeader.setTextSize(14);
        secHeader.setTypeface(null, Typeface.BOLD);
        secHeader.setTextColor(Color.BLACK);
        LinearLayout.LayoutParams secParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        secParams.topMargin = dp(12);
        secParams.bottomMargin = dp(8);
        secHeader.setLayoutParams(secParams);
        dialogLayout.addView(secHeader);

        addDialogDetail(dialogLayout, "Question 1:", questions[p1]);
        addDialogDetail(dialogLayout, "Answer 1:", answer1.getText().toString().trim());
        addDialogDetail(dialogLayout, "Question 2:", questions[p2]);
        addDialogDetail(dialogLayout, "Answer 2:", answer2.getText().toString().trim());
        addDialogDetail(dialogLayout, "Question 3:", questions[p3]);
        addDialogDetail(dialogLayout, "Answer 3:", answer3.getText().toString().trim());

        // Success checkmark
        AppCompatTextView successCheck = new AppCompatTextView(this);
        successCheck.setText("✓ This has been successfully registered.");
        successCheck.setTextSize(12);
        successCheck.setTextColor(Color.parseColor("#4CAF50"));
        successCheck.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams checkParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        checkParams.topMargin = dp(16);
        successCheck.setLayoutParams(checkParams);
        dialogLayout.addView(successCheck);

        dialogScroll.addView(dialogLayout);

        // Show dialog with account details
        new AlertDialog.Builder(this)
                .setTitle("Account Details")
                .setView(dialogScroll)
                .setPositiveButton("OK", (d, w) -> {
                    // After showing account details, show welcome page
                    Intent intent = new Intent(this, WelcomeActivity.class);
                    intent.putExtra("FIRST_NAME", fn);
                    intent.putExtra("LAST_NAME", ln);
                    startActivity(intent);
                    finish();
                })
                .setCancelable(false)
                .show();
    }

    private void addDialogDetail(LinearLayout parent, String label, String value) {
        AppCompatTextView labelView = new AppCompatTextView(this);
        labelView.setText(label);
        labelView.setTextSize(10);
        labelView.setTypeface(null, Typeface.BOLD);
        labelView.setTextColor(Color.parseColor("#666666"));
        LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        labelParams.topMargin = dp(4);
        labelView.setLayoutParams(labelParams);
        parent.addView(labelView);

        AppCompatTextView valueView = new AppCompatTextView(this);
        valueView.setText(value);
        valueView.setTextSize(12);
        valueView.setTextColor(Color.BLACK);
        LinearLayout.LayoutParams valueParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        valueParams.bottomMargin = dp(8);
        valueView.setLayoutParams(valueParams);
        parent.addView(valueView);
    }

    private void showAlert(String title, String msg) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(msg)
                .setPositiveButton("OK", null)
                .show();
    }

    private int dp(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}