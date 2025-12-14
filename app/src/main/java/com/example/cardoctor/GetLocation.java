package com.example.cardoctor;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.location.Address;
import android.location.Geocoder;
import android.location.LocationManager;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cardoctor.Utility.ProgressBar;
import com.example.cardoctor.Utility.StatusBarColorUtil;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.io.IOException;
import java.util.List;

public class GetLocation extends AppCompatActivity implements OnMapReadyCallback {

    private EditText search_bar;
    private TextView continue_btn;
    private ProgressBar progressBar;
    private GoogleMap mMap;
    private  TextView mySelectedLocation;


    public static int isLocationUpdated = 0;

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1001;

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarColorUtil.setStatusBarColor(this, R.color.main_orange);
        setContentView(R.layout.get_location);

        progressBar = new ProgressBar(this);
        bindingViews();

        checkLocationPermissions();


        // Inside onCreate() method or wherever appropriate
        continue_btn.setOnClickListener(view -> {
            ReturnSelectedLocation();
        });



        search_bar.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                // Perform search functionality here with the text in the EditText
                String searchText = search_bar.getText().toString().trim();
                searchLocation(searchText);
                return true; // Return true to indicate that the event has been handled
            }
            return false; // Return false to indicate that the event has not been handled
        });





    }//onCreate

    private void checkLocationPermissions() {
        // Check if location services are enabled
        if (!isLocationEnabled()) {
            // Location services are disabled, show an alert dialog to prompt the user to enable them
            showLocationAlertDialog();
        } else {
            // Location services are enabled, proceed with checking and requesting location permissions
            if (!hasLocationPermissions()) {
                requestLocationPermissions();
            } else {
                // Permissions are already granted, proceed with map initialization
                initializeMap();
            }
        }
    }


    private void bindingViews() {
        search_bar = findViewById(R.id.search_bar);
        continue_btn = findViewById(R.id.continue_btn);
        mySelectedLocation = findViewById(R.id.mySelectedLocation);
    }

    private boolean hasLocationPermissions() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                == PackageManager.PERMISSION_GRANTED;
    }



    private void requestLocationPermissions() {
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION},
                LOCATION_PERMISSION_REQUEST_CODE);
    }

    private void initializeMap() {
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map_fragment);
        assert mapFragment != null;
        mapFragment.getMapAsync(this);
    }

    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        // Add your map initialization code here
        // Enable the user's location on the map
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            mMap.setMyLocationEnabled(true);
        }

        // Move camera to current location when map is initialized for the first time
        mMap.setOnMapLoadedCallback(() -> {
            // Check if the current location marker already exists
            if (mMap != null && mMap.getMyLocation() != null) {
                mMap.clear(); // Clear existing markers
                LatLng currentLocation = new LatLng(mMap.getMyLocation().getLatitude(), mMap.getMyLocation().getLongitude());
                mMap.addMarker(new MarkerOptions().position(currentLocation).title("Your Location"));
                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(currentLocation, 15));
            }
        });

        // Add a map click listener to place marker and update the search_bar EditText
        mMap.setOnMapClickListener(latLng -> {
            // Clear existing markers
            mMap.clear();
            // Add a marker at the clicked location
            mMap.addMarker(new MarkerOptions().position(latLng));
            // Update the search_bar EditText with the clicked location's address
            confirmLocationDialog(getLocation(latLng));
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted, proceed with map initialization
                initializeMap();
            } else {
                // Permission denied, show a toast message or handle accordingly
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }


    private boolean isLocationEnabled() {
        LocationManager locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        return locationManager != null && locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
    }


    private void showLocationAlertDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Location services are disabled. Do you want to enable them?")
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, which) -> {
                    // Open location settings
                    startActivity(new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS));
                })
                .setNegativeButton("No", (dialog, which) -> {
                    // Close the app or handle accordingly
                    finish();
                });
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }


    private String getLocation(LatLng latLng) {
        Geocoder geocoder = new Geocoder(this);
        String myAddress = "Address not found";
        try {
            List<Address> addresses = geocoder.getFromLocation(latLng.latitude, latLng.longitude, 1);
            if (!addresses.isEmpty()) {
                Address address = addresses.get(0);
                // Split the address string using comma as delimiter
                String[] parts = address.getAddressLine(0).split(",");
                if (parts.length >= 2) {
                    // Concatenate the desired parts (index 1 and onwards) with a comma separator
                    StringBuilder locationBuilder = new StringBuilder();
                    for (int i = 1; i < parts.length; i++) {
                        locationBuilder.append(parts[i].trim());
                        if (i < parts.length - 1) {
                            locationBuilder.append(", ");
                        }
                    }
                    myAddress = locationBuilder.toString();
                } else {
                    // If there are fewer than 2 parts, just use the original address
                    myAddress = address.getAddressLine(0);
                }
            } else {
                Toast.makeText(this, "Address not found for the selected location", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return myAddress;
    }




    private void confirmLocationDialog(String location){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View layout_dialog = LayoutInflater.from(this).inflate(R.layout.select_location_dialog, null);
        builder.setView(layout_dialog);


        //binding
        ConstraintLayout confitm_btn = layout_dialog.findViewById(R.id.confirm_btn);
        ConstraintLayout cancel_btn = layout_dialog.findViewById(R.id.cancel_btn);
        TextView location_tv = layout_dialog.findViewById(R.id.location_tv);


        AlertDialog dialog = builder.create();
        dialog.setCancelable(false);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.CENTER);

        location_tv.setText(location);

        dialog.show();



        confitm_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mySelectedLocation.setText(location);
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



    private void searchLocation(String locationName){
        if (!locationName.isEmpty()) {
            Geocoder geocoder = new Geocoder(this);
            try {
                List<Address> addresses = geocoder.getFromLocationName(locationName, 1);
                if (!addresses.isEmpty()) {
                    Address address = addresses.get(0);
                    LatLng location = new LatLng(address.getLatitude(), address.getLongitude());
                    mMap.addMarker(new MarkerOptions().position(location).title(locationName));
                    mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 15));
                } else {
                    Toast.makeText(this, "Location not found", Toast.LENGTH_SHORT).show();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Toast.makeText(this, "Please enter a location", Toast.LENGTH_SHORT).show();
        }
    }


    private void ReturnSelectedLocation(){
        String selectedLocation = mySelectedLocation.getText().toString();
        if(!selectedLocation.equals("-- your location --")){
        Intent returnIntent = new Intent();
        returnIntent.putExtra("location", selectedLocation);
        setResult(RESULT_OK, returnIntent);
        finish();
        }else{

            Toast.makeText(this, "Please select a location to proceed..", Toast.LENGTH_LONG).show();
        }
    }




}
