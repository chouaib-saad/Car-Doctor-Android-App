package com.example.cardoctor;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cardoctor.Helpers.LocalStorage;
import com.example.cardoctor.Utility.CarInfoValidator;
import com.example.cardoctor.Utility.ProgressBar;
import com.example.cardoctor.Utility.StatusBarColorUtil;
import com.google.android.gms.vision.Frame;
import com.google.android.gms.vision.text.TextBlock;
import com.google.android.gms.vision.text.TextRecognizer;
import com.google.android.material.textfield.TextInputLayout;
import com.theartofdev.edmodo.cropper.CropImage;
import com.theartofdev.edmodo.cropper.CropImageView;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CarInfo extends AppCompatActivity {



    String[] carRef = {"TUN", "RS", "PE", "DIP"};
    ProgressBar progressBar;
    TextView model_selected,change_car_btn,repaire_location,cancel_btn,validate_btn;
    EditText nchassis_edt,first_number_mat,second_number_mat;
    LinearLayout add_service_btn;
    AutoCompleteTextView autoCompleteTextView;
    TextInputLayout dropDownMenu;
    LinearLayout repaire_location_btn;
    ImageView returnBTN,manif_logo,nchassi_ocr_btn,immat_ocr_btn;

    private static final int REQUEST_CAMERA_MATRICULATION = 100;
    private static final int REQUEST_CAMERA_CHASSI = 200;
    static final int REQUEST_STRING = 500;

    Bitmap bitmap;

    public static int SELECTED;


    @Override
    public void onBackPressed() {
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarColorUtil.setStatusBarColor(this, R.color.main_orange);
        setContentView(R.layout.car_info);

        progressBar = new ProgressBar(this);

        bindingViews();

        displayItemsOnDropMenu();

        setLogoAndModel();


        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedCar = (String) parent.getItemAtPosition(position);

                Toast.makeText(getApplicationContext(), "Selected car: " + selectedCar, Toast.LENGTH_SHORT).show();
                //displayCarLogo(selectedCar);

            }
        });


        repaire_location_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //startActivity(new Intent(CarInfo.this, GetLocation.class));
                // Request code to identify the request
                Intent intent = new Intent(CarInfo.this, GetLocation.class);
                startActivityForResult(intent, REQUEST_STRING);

            }
        });


        nchassi_ocr_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(ContextCompat.checkSelfPermission(CarInfo.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED){

                    ActivityCompat.requestPermissions(CarInfo.this,new String[]{
                            Manifest.permission.CAMERA
                    },REQUEST_CAMERA_CHASSI);
                }
                SELECTED = 1;
                startImageCapture(REQUEST_CAMERA_CHASSI);
            }
        });


        returnBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        immat_ocr_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(ContextCompat.checkSelfPermission(CarInfo.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED){

                    ActivityCompat.requestPermissions(CarInfo.this,new String[]{
                            Manifest.permission.CAMERA
                    },REQUEST_CAMERA_MATRICULATION);
                }

                SELECTED = 2;
                startImageCapture(REQUEST_CAMERA_MATRICULATION);
            }
        });




        change_car_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(CarInfo.this,SelectCar.class));
                finish();

            }
        });







        validate_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Validate chassis number
                boolean isChassisValid = CarInfoValidator.validateChassisNumber(nchassis_edt);
                // Validate immatriculation numbers
                boolean isImmatValid = CarInfoValidator.validateImmatriculationNumbers(first_number_mat, second_number_mat);
                // Validate location
                boolean isLocationValid = CarInfoValidator.validateLocation(repaire_location.getText().toString(),CarInfo.this);

                // Check if all validations pass
                if (isChassisValid && isImmatValid && isLocationValid) {
                    // Proceed with your action
                    Toast.makeText(CarInfo.this, "Validation successful. Proceeding...", Toast.LENGTH_SHORT).show();
                    progressBar.show();
                    //startActivity(new Intent(GetStarted.this,SelectCar.class));
                    startActivity(new Intent(CarInfo.this,Login.class));
                    closeProgress();
                } else {
                    // Display error message or handle validation failures
                    Toast.makeText(CarInfo.this, "Validation failed. Please check the fields.", Toast.LENGTH_SHORT).show();
                }
            }
        });







        first_number_mat.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                String inputText = charSequence.toString();
                if(inputText.length() == 3){
                    first_number_mat.clearFocus();
                    second_number_mat.requestFocus();
                }

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });












    } //end onCreate


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE == requestCode) {
            CropImage.ActivityResult result = CropImage.getActivityResult(data);
            if(resultCode  == RESULT_OK){

                assert result != null;
                Uri resultUri = result.getUri();
                try {
                    bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),resultUri);
                    getTextFromImage(bitmap);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }else if (resultCode == CropImage.CROP_IMAGE_ACTIVITY_RESULT_ERROR_CODE) {
                // Handle error
                assert result != null;
                Exception error = result.getError();
                Toast.makeText(this, "Error occurred: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }


        if (requestCode == REQUEST_STRING) {
            if (resultCode == RESULT_OK && data != null) {
                String location = data.getStringExtra("location");
                repaire_location.setText(location);
            } else {
                // Handle the case where the user canceled or the result is not OK
                Toast.makeText(this, "operation canceled", Toast.LENGTH_SHORT).show();
            }
        }

    }




    private  void getTextFromImage(Bitmap bitmap){
        TextRecognizer recognizer = new TextRecognizer.Builder(this).build();
        if(!recognizer.isOperational()){
            Toast.makeText(this, "Error Occurred !", Toast.LENGTH_SHORT).show();
        }else {
            Frame frame = new Frame.Builder().setBitmap(bitmap).build();
            SparseArray<TextBlock> textBlockSparseArray = recognizer.detect(frame);
            StringBuilder stringBuilder = new StringBuilder();
            for(int i=0 ;i<textBlockSparseArray.size();i++){

                TextBlock textBlock = textBlockSparseArray.valueAt(i);
                stringBuilder.append(textBlock.getValue());
                stringBuilder.append("\n");
            }

            if(SELECTED == 1){
                setChassiText(stringBuilder.toString());
            }else if(SELECTED == 2){
                setImmatText(stringBuilder.toString());
            }

        }
    }


    private void bindingViews() {
        manif_logo = findViewById(R.id.manif_logo);
        model_selected = findViewById(R.id.model_selected);
        change_car_btn = findViewById(R.id.change_car_btn);
        repaire_location = findViewById(R.id.repaire_location);
        cancel_btn = findViewById(R.id.cancel_btn);
        validate_btn = findViewById(R.id.continue_btn);
        nchassis_edt = findViewById(R.id.nchassis_edt);
        first_number_mat = findViewById(R.id.first_number_mat);
        second_number_mat = findViewById(R.id.second_number_mat);
        add_service_btn = findViewById(R.id.add_service_btn);
        autoCompleteTextView = findViewById(R.id.select_immat_ref);
        dropDownMenu = findViewById(R.id.dropDownMenuRef);
        immat_ocr_btn = findViewById(R.id.immat_ocr_btn);
        nchassi_ocr_btn = findViewById(R.id.nchassi_ocr_btn);
        nchassis_edt = findViewById(R.id.nchassis_edt);
        first_number_mat = findViewById(R.id.first_number_mat);
        second_number_mat = findViewById(R.id.second_number_mat);
        repaire_location_btn = findViewById(R.id.repaire_location_btn);
        returnBTN = findViewById(R.id.returnBTN);
        //progressBar.dismiss();
    }




    private void displayItemsOnDropMenu() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, carRef);
        autoCompleteTextView.setAdapter(adapter);
    }



    private void setChassiText(String string){
        nchassis_edt.setText(string);
        nchassis_edt.setEnabled(false);
    }




    private void setImmatText(String ocrOutput){

        String[] numbers = extractNumbers(ocrOutput);


        if (numbers != null) {
            first_number_mat.setText(numbers[0]);
            second_number_mat.setText(numbers[1]);
        } else {
            System.out.println("Unable to extract numbers.");
            Toast.makeText(this, "failed to extract numbers", Toast.LENGTH_SHORT).show();
        }

        //selectItemInAutoCompleteTextView("TNT");
        autoCompleteTextView.setEnabled(false);
        dropDownMenu.setEnabled(false);
        first_number_mat.setEnabled(false);
        second_number_mat.setEnabled(false);

    }


    public static String[] extractNumbers(String ocrOutput) {
        // Define pattern to match numbers surrounded by optional spaces and other characters
        Pattern pattern = Pattern.compile("(\\d+)\\D*(\\d+)");
        Matcher matcher = pattern.matcher(ocrOutput);

        // Find matches
        if (matcher.find()) {
            String leftNumber = matcher.group(1);
            String rightNumber = matcher.group(2);
            return new String[]{leftNumber, rightNumber};
        } else {
            return null; // No match found
        }
    }





    private void selectItemInAutoCompleteTextView(String item) {
        autoCompleteTextView.setText(item, false); // false to avoid triggering onItemClick
    }


    private void startImageCapture(int requestCode) {
        CropImage.activity().setGuidelines(CropImageView.Guidelines.ON).start(CarInfo.this);
    }



    private void setLogoAndModel() {
        // Retrieve the car title and logo from local storage
        String carModel = LocalStorage.getCarModel(this);
        int carLogoResId = LocalStorage.getCarLogo(this);

        // Set the car title to the appropriate TextView
        int index = carModel.indexOf("(");
        if (index != -1) { // Check if "(" exists in the string
            String substring = carModel.substring(0, index); // Get substring from start to "("
            model_selected.setText(substring);
        } else {
            // Handle case where "(" doesn't exist in the string
            model_selected.setText(carModel);
        }

        // Set the car logo to the ImageView
        if (carLogoResId != -1) {
            manif_logo.setImageResource(carLogoResId);
        } else {
            // Handle case when no logo is found (optional)
            // You can set a default image or handle it as per your requirement
            // For example, setting a default logo:
            manif_logo.setImageResource(R.drawable.mercedes);
        }
    }


    private void closeProgress(){
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                progressBar.dismiss();
            }
        }, 1000);
    }


}