package com.example.cardoctor.Utility;

import android.app.Activity;
import android.content.Context;
import android.widget.EditText;
import android.widget.Toast;

public class CarInfoValidator {

    public static boolean validateChassisNumber(EditText editText) {
        String val = editText.getText().toString().trim();
        if (val.isEmpty()) {
            editText.requestFocus();
            editText.setError("Chassis number cannot be empty");
            return false;
        }
        // Add more validation rules if needed
        return true;
    }

    public static boolean validateImmatriculationNumbers(EditText firstNumber, EditText secondNumber) {
        String val1 = firstNumber.getText().toString().trim();
        String val2 = secondNumber.getText().toString().trim();

        // Check if first number is empty
        if (val1.isEmpty()) {
            firstNumber.requestFocus();
            firstNumber.setError("First number cannot be empty");
            return false;
        }

        // Check if second number is empty
        if (val2.isEmpty()) {
            secondNumber.requestFocus();
            secondNumber.setError("Second number cannot be empty");
            return false;
        }

        // Add more validation logic if needed, such as length checks, format checks, etc.

        // If all validations pass
        return true;
    }


    public static boolean validateLocation(String location, Context context) {
        if (location.equals("Select a location")) {
            // Handle case where location is empty
            Toast.makeText(context, "please select a valid location", Toast.LENGTH_SHORT).show();
            return false;

        }
        // Add more validation rules if needed
        return true;
    }

    // Add more validation methods for other fields as required
}
