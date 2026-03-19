package com.example.ticketappdemo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.ticketappdemo.databaseDirectory.DatabaseHelper;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

public class ConfirmActivity extends AppCompatActivity {

    TextView tvPersons, tvPrice, tvTotal, tvPaymentMode;
    Button btnSave, btnViewAll;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm);

        tvPersons = findViewById(R.id.tvPersons);
        tvPrice = findViewById(R.id.tvPrice);
        tvTotal = findViewById(R.id.tvTotal);
        tvPaymentMode = findViewById(R.id.tvPaymentMode);
        btnSave = findViewById(R.id.btnSave);
        btnViewAll = findViewById(R.id.btnViewAll);

        db = new DatabaseHelper(this);

        Intent i = getIntent();
        final int persons = i.getIntExtra("persons", 0);
        final double price = i.getDoubleExtra("price", 0.0);
        final double total = i.getDoubleExtra("total", 0.0);
        final String paymentMode = i.getStringExtra("payment_mode");

        tvPersons.setText(String.valueOf(persons));
        tvPrice.setText(String.format(Locale.getDefault(), "%.2f", price));
        tvTotal.setText(String.format(Locale.getDefault(), "%.2f", total));
        tvPaymentMode.setText(paymentMode);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Capture date and time
                Date now = new Date();
                String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(now);
                String time = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(now);

                // Generate unique user id and serial no
                String userId = "USER-" + UUID.randomUUID().toString();
                String serialNo = "SNO-" + System.currentTimeMillis();

                String status = "Sold";

                long inserted = db.insertTicket(date, time, userId, price, persons, total, paymentMode, status, serialNo);

                if (inserted != -1) {
                    Toast.makeText(ConfirmActivity.this, "Saved successfully", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ConfirmActivity.this, "Save failed", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnViewAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent listIntent = new Intent(ConfirmActivity.this, ListActivity.class);
                startActivity(listIntent);
            }
        });
    }
}