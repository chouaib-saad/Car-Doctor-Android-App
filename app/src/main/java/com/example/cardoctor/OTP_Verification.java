package com.example.cardoctor;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.cardoctor.Helpers.User;
import com.example.cardoctor.Utility.ProgressBar;
import com.example.cardoctor.Utility.StatusBarColorUtil;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class OTP_Verification extends AppCompatActivity {

    private ImageView return_btn;
    private ConstraintLayout verify_btn;
    private TextView resend_otp,otp_sent_number;
    EditText otpNumber1, otpNumber2, otpNumber3, otpNumber4, otpNumber5,otpNumber6;


    private String phoneNumber ;
    private String email ;
    private String username ;
    private String password ;

    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarColorUtil.setStatusBarColor(this, R.color.main_orange);
        setContentView(R.layout.otp_verification);

        progressBar = new ProgressBar(this);

        bindingViews();

        setThePhoneNumber();

        setFocusChangeListeners();

        getDataFromIntent();




        return_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        verify_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                
                if(!areAllFieldsFilledWithNumbers()){
                    Toast.makeText(OTP_Verification.this, "Please ensure all fields are filled before proceeding..", Toast.LENGTH_SHORT).show();
                }else{

                    progressBar.show();
                    verifyOTP(getVerificationId(),getUserOtp());

                }


            }
        });


        resend_otp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phoneNumber = getIntent().getStringExtra("phoneNumber");
                PhoneAuthProvider.getInstance().verifyPhoneNumber(
                        "+216"+phoneNumber,
                        60,
                        TimeUnit.SECONDS,
                        OTP_Verification.this,
                        new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                            @Override
                            public void onVerificationCompleted(@NonNull PhoneAuthCredential phoneAuthCredential) {
                                // Auto-retrieval or instant verification completed. Proceed to verification.
                                signInWithPhoneAuthCredential(phoneAuthCredential);
                            }

                            @Override
                            public void onVerificationFailed(@NonNull FirebaseException e) {
                                // Handle error
                                Toast.makeText(OTP_Verification.this, "Verification failed", Toast.LENGTH_SHORT).show();
                            }

                            @Override
                            public void onCodeSent(@NonNull String newVerificationId, @NonNull PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                                // Code sent to the provided phone number again
                                // Save the new verification ID and token
                                // Show a message to the user
                                Toast.makeText(OTP_Verification.this, "Verification code resent", Toast.LENGTH_SHORT).show();
                                // Update the verification ID if needed
                                getIntent().putExtra("verificationId", newVerificationId);
                            }
                        });
            }
        });




    } //onCreate end




    private void bindingViews() {
        return_btn = findViewById(R.id.return_btn);
        verify_btn = findViewById(R.id.verify_btn);
        resend_otp = findViewById(R.id.resend_otp);
        otpNumber1 = findViewById(R.id.otp_number_1);
        otpNumber2 = findViewById(R.id.otp_number_2);
        otpNumber3 = findViewById(R.id.otp_number_3);
        otpNumber4 = findViewById(R.id.otp_number_4);
        otpNumber5 = findViewById(R.id.otp_number_5);
        otpNumber6 = findViewById(R.id.otp_number_6);
        otp_sent_number = findViewById(R.id.otp_sent_number);
    }


    private void hidePhoneNumber(String phone_number) {
        if (phone_number.length() >= 2) {
            String hidden_number = "+216 " + phone_number.substring(0, 2) + "  ** ** **";
            otp_sent_number.setText(hidden_number);
        }
    }

    private void setFocusChangeListeners() {
        otpNumber1.requestFocus();
        otpNumber1.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (otpNumber1.getText().toString().isEmpty()) {
                    otpNumber1.clearFocus();
                    otpNumber1.requestFocus();
                } else {
                    otpNumber2.requestFocus();
                }
                // Move cursor to the right
                otpNumber1.setSelection(otpNumber1.getText().length());
            }
        });

        otpNumber2.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (otpNumber2.getText().toString().isEmpty()) {
                    otpNumber2.clearFocus();
                    otpNumber1.requestFocus();
                } else {
                    otpNumber3.requestFocus();
                }
                // Move cursor to the right
                otpNumber2.setSelection(otpNumber2.getText().length());
            }
        });

        otpNumber3.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (otpNumber3.getText().toString().isEmpty()) {
                    otpNumber3.clearFocus();
                    otpNumber2.requestFocus();
                } else {
                    otpNumber4.requestFocus();
                }
                // Move cursor to the right
                otpNumber3.setSelection(otpNumber3.getText().length());
            }
        });

        otpNumber4.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (otpNumber4.getText().toString().isEmpty()) {
                    otpNumber4.clearFocus();
                    otpNumber3.requestFocus();
                } else {
                    otpNumber5.requestFocus();
                }
                // Move cursor to the right
                otpNumber4.setSelection(otpNumber4.getText().length());
            }
        });


        otpNumber5.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (otpNumber5.getText().toString().isEmpty()) {
                    otpNumber5.clearFocus();
                    otpNumber4.requestFocus();
                } else {
                    otpNumber6.requestFocus();
                }
                // Move cursor to the right
                otpNumber5.setSelection(otpNumber5.getText().length());
            }
        });


        otpNumber6.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (otpNumber6.getText().toString().isEmpty()) {
                    otpNumber6.clearFocus();
                    otpNumber5.requestFocus();
                }
                // Move cursor to the right
                otpNumber6.setSelection(otpNumber6.getText().length());
            }
        });
    }




    private void doneDialog(){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View layout_dialog = LayoutInflater.from(this).inflate(R.layout.success_dialog, null);
        builder.setView(layout_dialog);


        //bindings
        ConstraintLayout ok_btn = layout_dialog.findViewById(R.id.done_btn);


        AlertDialog dialog = builder.create();
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.CENTER);

        dialog.show();

        ok_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog.dismiss();
                startActivity(new Intent(OTP_Verification.this,Login.class));

            }
        });

    }





    private boolean areAllFieldsFilledWithNumbers() {
        return otpNumber1.length() == 1 &&
                otpNumber2.length() == 1 &&
                otpNumber3.length() == 1 &&
                otpNumber4.length() == 1 &&
                otpNumber5.length() == 1&&
                otpNumber6.length() == 1;
    }

    private String getUserOtp(){
        return otpNumber1.getText().toString().trim() +
                otpNumber2.getText().toString().trim() +
                otpNumber3.getText().toString().trim() +
                otpNumber4.getText().toString().trim() +
                otpNumber5.getText().toString().trim() +
                otpNumber6.getText().toString().trim();
    }

    private String getVerificationId(){
        return getIntent().getStringExtra("verificationId");
    }


    private void setThePhoneNumber(){
        String number = getIntent().getStringExtra("phoneNumber");
        hidePhoneNumber(number);
    }


        private void verifyOTP(String verificationId, String otpCode) {
            PhoneAuthCredential credential = PhoneAuthProvider.getCredential(verificationId, otpCode);
            signInWithPhoneAuthCredential(credential);
        }




    private void signInWithPhoneAuthCredential(PhoneAuthCredential credential) {
        FirebaseAuth.getInstance().signInWithCredential(credential)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Phone authentication successful", Toast.LENGTH_SHORT).show();
                        // Proceed with user registration

                        //test
                        Log.println(Log.DEBUG,"email",email);
                        Log.println(Log.DEBUG,"password",password);
                        System.out.println(email);
                        System.out.println(password);


                        createInWithEmailPassword(email,password);

                    } else {
                        // Handle authentication failure
                        Exception exception = task.getException();
                        if (exception instanceof FirebaseAuthInvalidCredentialsException) {
                            // Invalid verification code
                            Toast.makeText(this, "Invalid verification code", Toast.LENGTH_SHORT).show();
                        } else {
                            // Other errors
                            Toast.makeText(this, "Phone authentication failed: " + exception.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                        progressBar.dismiss();
                    }
                });
    }

    private void registerUser(String user) {

        if (user != null) {
            User userData = new User(user, phoneNumber, username, email);

            // Save the user data to Firestore
            FirebaseFirestore.getInstance().collection("users")
                    .document(user)
                    .set(userData)
                    .addOnSuccessListener(documentReference -> {
                        // Registration successful
                        progressBar.dismiss();
                        doneDialog();
                    })
                    .addOnFailureListener(e -> {
                        // Registration failed
                        Toast.makeText(this, "Registration failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        progressBar.dismiss();
                    });
        } else {
            // User is null
            Toast.makeText(this, "User is null", Toast.LENGTH_SHORT).show();
            progressBar.dismiss();
        }
    }









    // Method to authenticate with email/password
    private void createInWithEmailPassword(String email, String password) {
        FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        // Email/password authentication successful
                        Toast.makeText(this, "authentication successful", Toast.LENGTH_SHORT).show();
                        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
                        // Proceed with the application flow for authenticated users
                        if (user != null) {
                            // Register user data to Firestore
                            registerUser(user.getUid());
                        }else {

                            progressBar.dismiss();
                            Toast.makeText(this, "null not created !", Toast.LENGTH_SHORT).show();


                        }
                    } else {
                        // Email/password authentication failed
                        Exception exception = task.getException();
                        assert exception != null;
                        Toast.makeText(this, "Email/password authentication failed: " + exception.getCause(), Toast.LENGTH_SHORT).show();
                        Objects.requireNonNull(FirebaseAuth.getInstance().getCurrentUser()).delete();


                        progressBar.dismiss();
                    }
                });
    }




    private void getDataFromIntent(){
        phoneNumber = getIntent().getStringExtra("phoneNumber");
        email = getIntent().getStringExtra("email");
        username = getIntent().getStringExtra("username");
        password = getIntent().getStringExtra("password");
    }



}