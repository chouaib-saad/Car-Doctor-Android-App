package com.example.cardoctor.menu_frags;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.example.cardoctor.R;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class ReservationFrag extends Fragment {

    ConstraintLayout make_appointement_btn,book_a_date_btn;
    ImageView returnBTN;

    private ConstraintLayout constraintLayout;
    private TextView text,dates;
    private Calendar selectedDateTime;




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v =  inflater.inflate(R.layout.reservation_frag, container, false);
        bindingViews(v);


        // Set up onBackPressed() behavior
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Navigate back to the previous fragment
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        });

        returnBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });


        make_appointement_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                openNextFragment();


            }
        });






        book_a_date_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDialog();
            }
        });



        return v;
    }



    @SuppressLint("CutPasteId")
    private void bindingViews(View v){
        make_appointement_btn = v.findViewById(R.id.make_appointement_btn);
        returnBTN = v.findViewById(R.id.returnBTN);
        text = v.findViewById(R.id.showText);
        make_appointement_btn = v.findViewById(R.id.make_appointement_btn);
        book_a_date_btn = v.findViewById(R.id.book_a_date_btn);


    }



    private void openNextFragment(){
        // Open the next fragment
        PaymentMethod paymentMethod = new PaymentMethod();
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, paymentMethod);
        transaction.addToBackStack(null);
        transaction.commit();
    }



    private void openDialog() {
        selectedDateTime = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(getContext(), R.style.DialogTheme,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                        selectedDateTime.set(year, month, day);
                        if (isRestrictedDate(selectedDateTime) || selectedDateTime.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
                            Toast.makeText(requireActivity(), "Sorry, we're closed on this date.", Toast.LENGTH_SHORT).show();
                        } else {
                            openTimePicker();
                        }
                    }
                },
                selectedDateTime.get(Calendar.YEAR),
                selectedDateTime.get(Calendar.MONTH),
                selectedDateTime.get(Calendar.DAY_OF_MONTH)) {

            @Override
            public void onDateChanged(DatePicker view, int year, int month, int day) {
                super.onDateChanged(view, year, month, day);
                updateDatePickerTitle(view);
                highlightRestrictedDays(view);
            }

            private void updateDatePickerTitle(DatePicker view) {
                AlertDialog alertDialog = (AlertDialog) this.getDatePicker().getTag();
                if (alertDialog != null) {
                    alertDialog.getButton(DialogInterface.BUTTON_POSITIVE)
                            .setTextColor(getResources().getColor(R.color.black)); // Set color of OK button to black
                }
            }

            private void highlightRestrictedDays(DatePicker view) {
                Calendar cal = Calendar.getInstance();
                cal.set(view.getYear(), view.getMonth(), view.getDayOfMonth());
                if (isRestrictedDate(cal) || cal.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
                    TextView restrictedDateTextView = findRestrictedDateTextView(view);
                    if (restrictedDateTextView != null) {
                        restrictedDateTextView.setTextColor(getResources().getColor(R.color.text_red)); // Highlight restricted days in red
                    }
                }
            }

            private TextView findRestrictedDateTextView(DatePicker view) {
                int day = view.getDayOfMonth();
                for (int i = 0; i < view.getChildCount(); i++) {
                    View child = view.getChildAt(i);
                    if (child instanceof TextView) {
                        TextView tv = (TextView) child;
                        if (Integer.parseInt(tv.getText().toString()) == day) {
                            return tv;
                        }
                    }
                }
                return null;
            }
        };

        Calendar minDate = Calendar.getInstance();
        minDate.add(Calendar.DAY_OF_MONTH, 1); // Minimum date is tomorrow
        dialog.getDatePicker().setMinDate(minDate.getTimeInMillis());

        Calendar maxDate = Calendar.getInstance();
        maxDate.add(Calendar.YEAR, 10); // Maximum date is 10 years from now
        dialog.getDatePicker().setMaxDate(maxDate.getTimeInMillis());

        dialog.show();
    }


    private void openTimePicker() {
        int hour = selectedDateTime.get(Calendar.HOUR_OF_DAY);
        int minute = selectedDateTime.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(getContext(), R.style.DialogTheme, new TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker timePicker, int hour, int minute) {
                selectedDateTime.set(Calendar.HOUR_OF_DAY, hour);
                selectedDateTime.set(Calendar.MINUTE, minute);
                checkDateTime(selectedDateTime);
            }
        }, hour, minute, false);

        timePickerDialog.setCustomTitle(new TextView(getContext())); // Set an empty title
        timePickerDialog.show();

        // Show hint for available hours as a popup window
        View popupView = getLayoutInflater().inflate(R.layout.popup_hint, null);
        TextView textView = popupView.findViewById(R.id.popup_hint_text);
        TextView dates = popupView.findViewById(R.id.dates);
        StringBuilder hint = new StringBuilder("Available hours: ");
        int[] allowedHours = {8, 8, 9, 9, 10, 10, 11, 11, 14, 14, 15, 15, 16, 16};
        for (int i = 0; i < allowedHours.length; i++) {
            hint.append(allowedHours[i]);
            if (i % 2 == 0) {
                hint.append(":00");
                hint.append(", ");
            } else {
                hint.append(":30");
                if (i < allowedHours.length - 1) {
                    hint.append(", ");
                }
            }
        }
        //textView.setText(hint.toString());
        dates.setText(hint.toString().substring(16));

        AlertDialog.Builder popupBuilder = new AlertDialog.Builder(getContext(), R.style.DialogTheme);
        popupBuilder.setView(popupView);
        AlertDialog popupDialog = popupBuilder.create();
        popupDialog.show();
    }



    private void checkDateTime(Calendar selectedDateTime) {
        int hourOfDay = selectedDateTime.get(Calendar.HOUR_OF_DAY);
        int minute = selectedDateTime.get(Calendar.MINUTE);

        // Check if the selected time is within the allowed range
        int[] allowedHours = {8, 9, 10, 11, 14, 15, 16};
        boolean isValidTime = false;
        for (int allowedHour : allowedHours) {
            if (hourOfDay == allowedHour) {
                isValidTime = true;
                break;
            }
        }
        if (!isValidTime) {
            Toast.makeText(requireContext(), "Sorry, we're closed at that time.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check if selected time is valid (30-minute interval)
        if (!(minute == 0 || minute == 30)) {
            Toast.makeText(requireContext(), "Please select a valid time slot (30-minute interval).", Toast.LENGTH_SHORT).show();
            return;
        }

        // Display booked date and time
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault());
        String formattedDateTime = sdf.format(selectedDateTime.getTime());
        text.setText("Booked on: " + formattedDateTime);
    }




    private boolean isRestrictedDate(Calendar date) {
        int month = date.get(Calendar.MONTH);
        int day = date.get(Calendar.DAY_OF_MONTH);

        // List of restricted dates
        int[][] restrictedDates = {
                {Calendar.JANUARY, 1},
                {Calendar.MARCH, 20},
                {Calendar.APRIL, 9},
                {Calendar.MAY, 1},
                {Calendar.JULY, 25},
                {Calendar.AUGUST, 13},
                {Calendar.OCTOBER, 15},
                {Calendar.DECEMBER, 17}
        };

        for (int[] restrictedDate : restrictedDates) {
            if (month == restrictedDate[0] && day == restrictedDate[1]) {
                return true;
            }
        }

        return false;
    }


}