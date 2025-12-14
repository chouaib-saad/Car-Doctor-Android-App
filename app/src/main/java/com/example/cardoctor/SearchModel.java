package com.example.cardoctor;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cardoctor.Helpers.LocalStorage;
import com.example.cardoctor.Utility.ProgressBar;
import com.example.cardoctor.Utility.StatusBarColorUtil;

import java.util.ArrayList;
import java.util.List;

public class SearchModel extends AppCompatActivity implements RecyclerViewAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private RecyclerViewAdapter adapter;
    private List<String> dataList;
    private List<String> filteredList;

    private ImageView returnButton;
    private TextView cancel_btn,search_title,noResultText;
    private String selectedCarManufacturer = "Manufactorer";
    private EditText searchView;
    ProgressBar progressBar;






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarColorUtil.setStatusBarColor(this, R.color.white);
        setContentView(R.layout.search_model);


        progressBar = new ProgressBar(this);
        bindingViews();

        setTheTitle();

      /*  dataList = new ArrayList<>();

        // Add dummy data (replace with your actual data)
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");
        dataList.add("------");

        */

        dataList = new ArrayList<>(); // Initialize dataList here
        filteredList = new ArrayList<>(); // Initialize filteredList here

        List<String> models = CarModelData.getModelsForManufacturer(selectedCarManufacturer);

        if (models != null) {
            //the real list
            dataList.addAll(models);
            //the filtered list
            filteredList.addAll(models);
        }



        // Initialize and set up the adapter
        adapter = new RecyclerViewAdapter(this, filteredList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);



        searchView.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });



        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });


        cancel_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });


    }

    @SuppressLint("SetTextI18n")
    private void setTheTitle() {
        selectedCarManufacturer = getIntent().getStringExtra("selected_car");
        search_title.setText("Which "+selectedCarManufacturer+" Model?");

    }


    private void bindingViews() {
        returnButton = findViewById(R.id.return_btn);
        cancel_btn = findViewById(R.id.cancel_btn);
        search_title = findViewById(R.id.title);
        searchView = findViewById(R.id.search_view);
        recyclerView = findViewById(R.id.recycler_view);
        noResultText = findViewById(R.id.no_result_text);

        progressBar.dismiss();
    }


    @SuppressLint("NotifyDataSetChanged")
    private void filter(String text) {
        filteredList.clear();
        if (text.isEmpty()) {
            filteredList.addAll(dataList);
        } else {
            text = text.toLowerCase();
            for (String model : dataList) {
                if (model.toLowerCase().contains(text)) {
                    filteredList.add(model);
                }
            }
        }
        adapter.notifyDataSetChanged();

        // Show or hide the "No model found" message based on the filtered list
        if (filteredList.isEmpty()) {
            noResultText.setVisibility(View.VISIBLE); // Show the message
        } else {
            noResultText.setVisibility(View.GONE); // Hide the message
        }
    }

    @Override
    public void onItemClick(String model) {
        //Toast.makeText(this, "Selected model: " + model, Toast.LENGTH_SHORT).show();
        saveCarModel(model); // Save the selected car model
        startActivity(model);
    }







    private void startActivity(String selectedCar){
        progressBar.show();
        //Intent intent = new Intent(SearchModel.this, Login.class);
        Intent intent = new Intent(SearchModel.this, CarInfo.class);
        intent.putExtra("Selected_model", selectedCar);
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



    private void saveCarModel(String selectedModel) {
        LocalStorage.saveCarModel(this, selectedModel); // Save the selected car model
    }


}