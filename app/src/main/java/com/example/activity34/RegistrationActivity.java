package com.example.activity34;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Calendar;

public class RegistrationActivity extends AppCompatActivity {

    private static final int CAMERA_PERMISSION_CODE = 101;
    private ActivityResultLauncher<Intent> cameraLauncher;

    private AppCompatEditText username, password, confirmPass, firstName, lastName, email, address, contact;
    private AppCompatEditText answer1, answer2, answer3;
    private AppCompatTextView dateText;
    private RadioGroup genderGroup;
    private Spinner spinner1, spinner2, spinner3;
    private ArrayList<AppCompatCheckBox> hobbiesCheckBoxes = new ArrayList<>();
    private ImageView photoImageView;
    private String selectedDate = "";
    private String photoPath = null;
    private String[] questions = {"What is your pet's name?", "What is your mother's maiden name?",
            "What is your favorite color?", "What city were you born in?",
            "What is your favorite food?"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize camera launcher
        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Bundle extras = result.getData().getExtras();
                        Bitmap imageBitmap = (Bitmap) extras.get("data");
                        photoImageView.setImageBitmap(imageBitmap);
                        photoPath = saveBitmapToFile(imageBitmap);
                    }
                }
        );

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

        addLabel(layout, "Take a Photo");

        photoImageView = new ImageView(this);
        LinearLayout.LayoutParams imageParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(200));
        imageParams.bottomMargin = dp(12);
        photoImageView.setLayoutParams(imageParams);
        photoImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        photoImageView.setBackgroundColor(Color.parseColor("#F0F0F0"));
        layout.addView(photoImageView);

        AppCompatButton takePhotoBtn = new AppCompatButton(this);
        takePhotoBtn.setText("Click Here to Take Photo");
        takePhotoBtn.setTextColor(Color.WHITE);
        takePhotoBtn.setBackgroundColor(Color.parseColor("#2196F3"));
        takePhotoBtn.setPadding(dp(16), dp(12), dp(16), dp(12));
        takePhotoBtn.setAllCaps(true);
        addViewWithMargin(layout, takePhotoBtn, 0, 16);

        takePhotoBtn.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
            } else {
                openCamera();
            }
        });

        addLabel(layout, "Email Address");
        email = addEmailEditText(layout);

        addLabel(layout, "Date of Birth (Click to Select)");
        dateText = new AppCompatTextView(this);
        dateText.setHint("Select Date");
        dateText.setTextColor(Color.BLACK);
        dateText.setTextSize(16);
        dateText.setPadding(dp(12), dp(12), dp(12), dp(12));
        dateText.setBackground(createBorderDrawable());
        dateText.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) -> {
                selectedDate = (m + 1) + "/" + d + "/" + y;
                dateText.setText(selectedDate);
                dateText.setTextColor(Color.BLACK);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });
        addViewWithMargin(layout, dateText, 0, 16);

        addLabel(layout, "Gender");
        genderGroup = new RadioGroup(this);
        genderGroup.setOrientation(RadioGroup.HORIZONTAL);

        AppCompatRadioButton male = new AppCompatRadioButton(this);
        male.setText("Male");
        male.setTextColor(Color.BLACK);
        male.setTextSize(16);
        male.setPadding(0, 0, dp(16), 0);
        genderGroup.addView(male);

        AppCompatRadioButton female = new AppCompatRadioButton(this);
        female.setText("Female");
        female.setTextColor(Color.BLACK);
        female.setTextSize(16);
        female.setPadding(0, 0, dp(16), 0);
        genderGroup.addView(female);

        AppCompatRadioButton other = new AppCompatRadioButton(this);
        other.setText("Other");
        other.setTextColor(Color.BLACK);
        other.setTextSize(16);
        genderGroup.addView(other);

        addViewWithMargin(layout, genderGroup, 0, 16);

        addLabel(layout, "Address");
        address = addEditText(layout, false);

        addLabel(layout, "Contact Number");
        contact = addPhoneEditText(layout);

        AppCompatTextView hobbiesLabel = new AppCompatTextView(this);
        hobbiesLabel.setText("Hobbies");
        hobbiesLabel.setTextSize(16);
        hobbiesLabel.setTextColor(Color.BLACK);
        hobbiesLabel.setTypeface(null, Typeface.BOLD);
        addViewWithMargin(layout, hobbiesLabel, 0, 8);

        String[] hobbies = {"Reading", "Dancing", "Cooking", "Gaming", "Sports",
                "Music", "Painting", "Traveling", "Photography", "Writing"};
        for (String h : hobbies) {
            AppCompatCheckBox cb = new AppCompatCheckBox(this);
            cb.setText(h);
            cb.setTextColor(Color.BLACK);
            cb.setTextSize(16);
            cb.setPadding(dp(8), dp(4), dp(8), dp(4));
            layout.addView(cb);
            hobbiesCheckBoxes.add(cb);
        }

        addSpacer(layout, 16);

        AppCompatTextView securityLabel = new AppCompatTextView(this);
        securityLabel.setText("3 Security Questions");
        securityLabel.setTextSize(16);
        securityLabel.setTextColor(Color.BLACK);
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
        registerBtn.setPadding(dp(16), dp(12), dp(16), dp(12));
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
        label.setTextColor(Color.BLACK);
        label.setTypeface(null, Typeface.BOLD);
        addViewWithMargin(parent, label, 0, 4);
    }

    private AppCompatEditText addEditText(LinearLayout parent, boolean isPassword) {
        AppCompatEditText editText = new AppCompatEditText(this);
        if (isPassword) {
            editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        }
        editText.setTextColor(Color.BLACK);
        editText.setHintTextColor(Color.parseColor("#999999"));
        editText.setTextSize(16);
        editText.setPadding(dp(12), dp(12), dp(12), dp(12));
        editText.setBackground(createBorderDrawable());
        addViewWithMargin(parent, editText, 0, 16);
        return editText;
    }

    private AppCompatEditText addEmailEditText(LinearLayout parent) {
        AppCompatEditText editText = new AppCompatEditText(this);
        editText.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        editText.setTextColor(Color.BLACK);
        editText.setHintTextColor(Color.parseColor("#999999"));
        editText.setTextSize(16);
        editText.setPadding(dp(12), dp(12), dp(12), dp(12));
        editText.setBackground(createBorderDrawable());
        addViewWithMargin(parent, editText, 0, 16);
        return editText;
    }

    private AppCompatEditText addPhoneEditText(LinearLayout parent) {
        AppCompatEditText editText = new AppCompatEditText(this);
        editText.setInputType(InputType.TYPE_CLASS_PHONE);
        editText.setTextColor(Color.BLACK);
        editText.setHintTextColor(Color.parseColor("#999999"));
        editText.setTextSize(16);
        editText.setPadding(dp(12), dp(12), dp(12), dp(12));
        editText.setBackground(createBorderDrawable());
        addViewWithMargin(parent, editText, 0, 16);
        return editText;
    }

    private Spinner addSpinner(LinearLayout parent) {
        Spinner spinner = new Spinner(this);

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_item, questions) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View v = super.getView(position, convertView, parent);
                if (v instanceof android.widget.TextView) {
                    android.widget.TextView tv = (android.widget.TextView) v;
                    tv.setTextColor(Color.BLACK);
                    tv.setTextSize(16);
                    tv.setPadding(dp(12), dp(8), dp(12), dp(8));
                }
                return v;
            }

            @Override
            public android.view.View getDropDownView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View v = super.getDropDownView(position, convertView, parent);
                if (v instanceof android.widget.TextView) {
                    android.widget.TextView tv = (android.widget.TextView) v;
                    tv.setTextColor(Color.WHITE);
                    tv.setTextSize(16);
                    tv.setPadding(dp(12), dp(8), dp(12), dp(8));
                }
                return v;
            }
        };
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setPadding(dp(12), dp(12), dp(40), dp(12));
        spinner.setBackground(createSpinnerDrawable());
        addViewWithMargin(parent, spinner, 0, 12);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> p, View v, int pos, long id) {
                // Ensure selected item text is visible/styled
                if (v instanceof android.widget.TextView) {
                    android.widget.TextView tv = (android.widget.TextView) v;
                    tv.setTextColor(Color.BLACK);
                    tv.setTextSize(16);
                    tv.setPadding(dp(12), dp(8), dp(12), dp(8));
                }

                // Avoid duplicate-checking until all three spinners are initialized
                if (spinner1 != null && spinner2 != null && spinner3 != null) {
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
        ArrayList<String> selectedFinal = new ArrayList<>();
        for (AppCompatCheckBox cb : hobbiesCheckBoxes) {
            if (cb.isChecked()) {
                selectedFinal.add(cb.getText().toString());
            }
        }
            if (selectedFinal.isEmpty()) {
                return "none";
        }
        return String.join(", ", selectedFinal);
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
                photoPath == null ||
                email.getText().toString().trim().isEmpty() ||
                selectedDate.isEmpty() ||
                getSelectedHobbies().equals("none") ||
                address.getText().toString().trim().isEmpty() ||
                contact.getText().toString().trim().isEmpty() ||
                answer1.getText().toString().trim().isEmpty() ||
                answer2.getText().toString().trim().isEmpty() ||
                answer3.getText().toString().trim().isEmpty()) {
            showAlert("ATTENTION!", "All fields are required!");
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
        String user = username.getText().toString().trim();
        String pass = password.getText().toString().trim();

        // Create scrollable dialog content with account details
        ScrollView dialogScroll = new ScrollView(this);
        LinearLayout dialogLayout = new LinearLayout(this);
        dialogLayout.setOrientation(LinearLayout.VERTICAL);
        dialogLayout.setPadding(dp(16), dp(8), dp(16), dp(8));

        // Add all account details
        addDialogDetail(dialogLayout, "USERNAME:", user);
        addDialogDetail(dialogLayout, "PASSWORD:", pass);
        addDialogDetail(dialogLayout, "FIRST NAME:", fn);
        addDialogDetail(dialogLayout, "LAST NAME:", ln);
        addDialogDetail(dialogLayout, "EMAIL:", email.getText().toString().trim());
        addDialogDetail(dialogLayout, "DATE OF BIRTH:", selectedDate);
        addDialogDetail(dialogLayout, "GENDER:", getSelectedGender());
        addDialogDetail(dialogLayout, "ADDRESS:", address.getText().toString().trim());
        addDialogDetail(dialogLayout, "CONTACT NUMBER:", contact.getText().toString().trim());
        addDialogDetail(dialogLayout, "HOBBIES:", getSelectedHobbies());

        // Security Questions Section
        addDialogDetail(dialogLayout, "SECURITY QUESTIONS:", "");
        addDialogDetail(dialogLayout, "Question 1:", questions[p1]);
        addDialogDetail(dialogLayout, "Answer 1:", answer1.getText().toString().trim());
        addDialogDetail(dialogLayout, "Question 2:", questions[p2]);
        addDialogDetail(dialogLayout, "Answer 2:", answer2.getText().toString().trim());
        addDialogDetail(dialogLayout, "Question 3:", questions[p3]);
        addDialogDetail(dialogLayout, "Answer 3:", answer3.getText().toString().trim());

        dialogScroll.addView(dialogLayout);

        // Show dialog with account details
        new AlertDialog.Builder(this)
                .setTitle("Account Details")
                .setView(dialogScroll)
                .setPositiveButton("PROCEED", (d, w) -> {
                    // Add account to MainActivity's list
                    MainActivity.accounts.add(new MainActivity.Account(user, pass, fn, ln, photoPath));

                    // Show Toast when dialog is dismissed
                    Toast.makeText(this, "✓ Successfully Registered!", Toast.LENGTH_LONG).show();

                    // Go back to login activity
                    finish();
                })
                .setCancelable(false)
                .show();
    }

    private void addDialogDetail(LinearLayout parent, String label, String value) {
        AppCompatTextView textView = new AppCompatTextView(this);
        textView.setText(label + " " + value);
        textView.setTextSize(12);
        int nightModeFlags = getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
        if (nightModeFlags == android.content.res.Configuration.UI_MODE_NIGHT_YES) {
            textView.setTextColor(Color.WHITE);
        } else {
            textView.setTextColor(Color.BLACK);
        }
        parent.addView(textView);
    }

    private void showAlert(String title, String msg) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(msg)
                .setPositiveButton("OK", null)
                .show();
    }

    private android.graphics.drawable.GradientDrawable createBorderDrawable() {
        android.graphics.drawable.GradientDrawable drawable = new android.graphics.drawable.GradientDrawable();
        drawable.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
        drawable.setColor(Color.WHITE);
        drawable.setStroke(dp(1), Color.parseColor("#CCCCCC"));
        drawable.setCornerRadius(dp(4));
        return drawable;
    }

    private android.graphics.drawable.LayerDrawable createSpinnerDrawable() {
        android.graphics.drawable.GradientDrawable border = new android.graphics.drawable.GradientDrawable();
        border.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
        border.setColor(Color.WHITE);
        border.setStroke(dp(1), Color.parseColor("#CCCCCC"));
        border.setCornerRadius(dp(4));

        android.graphics.Path trianglePath = new android.graphics.Path();
        trianglePath.moveTo(0, 0);
        trianglePath.lineTo(dp(8), 0);
        trianglePath.lineTo(dp(4), dp(6));
        trianglePath.close();

        android.graphics.drawable.ShapeDrawable triangle = new android.graphics.drawable.ShapeDrawable(
                new android.graphics.drawable.shapes.PathShape(trianglePath, dp(8), dp(6))
        );
        triangle.getPaint().setColor(Color.parseColor("#666666"));
        triangle.setIntrinsicWidth(dp(8));
        triangle.setIntrinsicHeight(dp(6));

        android.graphics.drawable.LayerDrawable layerDrawable = new android.graphics.drawable.LayerDrawable(
                new android.graphics.drawable.Drawable[]{border, triangle}
        );

        layerDrawable.setLayerInset(0, 0, 0, 0, 0);
        layerDrawable.setLayerGravity(1, android.view.Gravity.END | android.view.Gravity.CENTER_VERTICAL);
        layerDrawable.setLayerInset(1, 0, 0, dp(16), 0);

        return layerDrawable;
    }

    private void openCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        try {
            cameraLauncher.launch(cameraIntent);
        } catch (Exception e) {
            Toast.makeText(this, "No camera app found!", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera();
            } else {
                Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private String saveBitmapToFile(Bitmap bitmap) {
        try {
            File photoFile = new File(getFilesDir(), "photo_" + System.currentTimeMillis() + ".jpg");
            FileOutputStream fos = new FileOutputStream(photoFile);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
            fos.close();
            return photoFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private int dp(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}
