package com.example.cardoctor;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.GridLayout;
import android.widget.ImageView;

import com.example.cardoctor.Helpers.LocalStorage;
import com.example.cardoctor.Utility.ProgressBar;
import com.example.cardoctor.Utility.StatusBarColorUtil;

public class SelectCar extends AppCompatActivity {


    String[] carNames = {"Volkswagen", "Hyundai", "Toyota", "BMW", "Nissan", "Ford", "Skoda", "Porsche", "Lexus", "Land Rover", "Mercedes-Benz", "Isuzu", "GMC", "Jaguar", "Mitsubishi", "Kia", "Mazda", "Chevrolet", "Geely", "Chrysler", "Dodge", "Cadillac", "Infiniti", "Renault", "Audi", "Mercury"};
    int[] carLogos = {R.drawable.wolsvagen, R.drawable.hundai, R.drawable.tuota, R.drawable.bmw, R.drawable.nissan, R.drawable.ford, R.drawable.skoda, R.drawable.porch, R.drawable.lio, R.drawable.landrover, R.drawable.mercedes, R.drawable.izuzu, R.drawable.gmc, R.drawable.jaguar, R.drawable.unkown_logo, R.drawable.kia, R.drawable.mazda, R.drawable.chevrolet, R.drawable.gleey, R.drawable.chrysler, R.drawable.dodge, R.drawable.cadillac, R.drawable.infiniti, R.drawable.renault, R.drawable.audi, R.drawable.mercury};

    ProgressBar progressBar;
    GridLayout gridLayout;
    AutoCompleteTextView autoCompleteTextView;
    ImageView returnButton,add_other;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarColorUtil.setStatusBarColor(this, R.color.white);
        setContentView(R.layout.select_car);

        progressBar = new ProgressBar(this);
        bindingViews();
        setupLogoClickListeners();
        displayItemsOnDropMenu();



            autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    String selectedCar = (String) parent.getItemAtPosition(position);

                    //Toast.makeText(getApplicationContext(), "Selected car: " + selectedCar, Toast.LENGTH_SHORT).show();
                    //displayCarLogo(selectedCar);
                    int carLogoResId = carLogos[position];
                    saveCarInfo(selectedCar, carLogoResId);
                    startActivity(selectedCar);

                }
            });


        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });




        add_other.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addOtherDialog();
            }
        });


    }  //onCreate end



    private void displayItemsOnDropMenu() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, carNames);
        autoCompleteTextView.setAdapter(adapter);
    }


    private void setupLogoClickListeners() {
        int usableViews = gridLayout.getChildCount() - 5;
        for (int i = 0; i < usableViews; i++) {
            final int position = i;
            ImageView imageView = (ImageView) gridLayout.getChildAt(position);
            imageView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Get the name of the selected logo based on its position
                    String selectedLogoName = carNames[position];
                    int carLogoResId = carLogos[position];

                    // Save car info
                    saveCarInfo(selectedLogoName, carLogoResId);

                    // Show a toast with the name of the selected logo
                    //Toast.makeText(SelectCar.this, "Selected logo: " + selectedLogoName, Toast.LENGTH_SHORT).show();
                    startActivity(selectedLogoName);
                }
            });
        }
    }




    private void displayCarLogo(String selectedCar) {
        for (int i = 0; i < carNames.length; i++) {
            if (carNames[i].equals(selectedCar)) {
                ImageView imageView = (ImageView) gridLayout.getChildAt(i);
                if (imageView != null) {
                    // Perform any action you want with the selected car logo
                    // For now, I'm just showing a toast with the selected car name
                    //Toast.makeText(getApplicationContext(), "Selected car: " + selectedCar, Toast.LENGTH_SHORT).show();
                    startActivity(selectedCar);

                }
                break;
            }
        }
    }



    private void bindingViews() {
        gridLayout = findViewById(R.id.gridLayout);
        returnButton = findViewById(R.id.return_row);
        autoCompleteTextView = findViewById(R.id.select_manufacture);
        add_other = findViewById(R.id.add_other);
        progressBar.dismiss();
    }

    private void startActivity(String selectedCar){
        progressBar.show();
        Intent intent = new Intent(SelectCar.this, SearchModel.class);
        intent.putExtra("selected_car", selectedCar);
        startActivity(intent);
        closeProgress();
    }


    private void closeProgress(){
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                progressBar.dismiss();
            }
        }, 1000);
    }


    private void saveCarInfo(String selectedCar, int carLogoResId) {
        // Log the car logo resource ID before saving
        Log.d("SaveCarInfo", "Selected car: " + selectedCar + ", Car logo res ID: " + carLogoResId);
        LocalStorage.saveCarInfo(this, selectedCar, carLogoResId);
    }






    private void addOtherDialog(){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View layout_dialog = LayoutInflater.from(this).inflate(R.layout.request_car_dialog, null);
        builder.setView(layout_dialog);


        //binding
        ConstraintLayout request_btn = layout_dialog.findViewById(R.id.request_btn);
        ConstraintLayout cancel_btn = layout_dialog.findViewById(R.id.cancel_btn);


        AlertDialog dialog = builder.create();
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.CENTER);

        dialog.show();



        request_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //open request activity here
                dialog.dismiss();
            }
        });

        cancel_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

    }







}