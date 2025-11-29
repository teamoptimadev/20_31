package com.example.a20_31;


import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerTheme;
    EditText editQuantity;
    Button btnPickDate, btnOrder;
    TextView textSummary;

    int selectedYear, selectedMonth, selectedDay;
    boolean dateSelected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerTheme = findViewById(R.id.spinnerTheme);
        editQuantity = findViewById(R.id.editQuantity);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnOrder = findViewById(R.id.btnOrder);
        textSummary = findViewById(R.id.textSummary);

        String[] themes = {"Birthday", "Wedding", "Baby Shower", "Corporate Event", "Festival Theme"};

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, themes);
        spinnerTheme.setAdapter(adapter);

        btnPickDate.setOnClickListener(v -> openDatePicker());

        btnOrder.setOnClickListener(v -> placeOrder());
    }

    private void openDatePicker() {
        Calendar c = Calendar.getInstance();

        DatePickerDialog dp = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    selectedYear = year;
                    selectedMonth = month + 1;
                    selectedDay = dayOfMonth;
                    dateSelected = true;

                    btnPickDate.setText("Date: " + selectedDay + "/" + selectedMonth + "/" + selectedYear);
                },
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)
        );

        dp.show();
    }

    private void placeOrder() {
        String theme = spinnerTheme.getSelectedItem().toString();
        String qtyStr = editQuantity.getText().toString().trim();

        if (qtyStr.isEmpty()) {
            textSummary.setText("Enter quantity.");
            return;
        }

        if (!dateSelected) {
            textSummary.setText("Please select an event date.");
            return;
        }

        int quantity = Integer.parseInt(qtyStr);

        String summary =
                "Order Summary:\n\n" +
                        "Theme: " + theme + "\n" +
                        "Quantity: " + quantity + "\n" +
                        "Event Date: " + selectedDay + "/" + selectedMonth + "/" + selectedYear + "\n" +
                        "Order placed successfully!";

        textSummary.setText(summary);
    }
}
