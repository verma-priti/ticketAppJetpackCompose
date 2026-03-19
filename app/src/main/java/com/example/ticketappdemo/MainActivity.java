package com.example.ticketappdemo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etPerson, etPrice;
    TextView tvTotal;
    Button btnCard, btnUpi, btnCash;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPerson = findViewById(R.id.etPerson);
        etPrice = findViewById(R.id.etPrice);
        tvTotal = findViewById(R.id.tvTotal);
        btnCard = findViewById(R.id.btnCard);
        btnUpi = findViewById(R.id.btnUpi);
        btnCash = findViewById(R.id.btnCash);

        // Auto calculate total
        TextWatcher calculateWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTotal();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        etPerson.addTextChangedListener(calculateWatcher);
        etPrice.addTextChangedListener(calculateWatcher);

        // Payment buttons
        View.OnClickListener payClick = v -> {
            String mode = (v == btnCard) ? "CARD" : (v == btnUpi ? "UPI" : "CASH");

            String sPerson = etPerson.getText().toString().trim();
            String sPrice = etPrice.getText().toString().trim();

            if (sPerson.isEmpty() || sPrice.isEmpty()) {
                Toast.makeText(this, "Enter Persons and Ticket Price", Toast.LENGTH_SHORT).show();
                return;
            }

            int persons = Integer.parseInt(sPerson);
            double price = Double.parseDouble(sPrice);
            double total = persons * price;

            Intent i = new Intent(MainActivity.this, ConfirmActivity.class);
            i.putExtra("persons", persons);
            i.putExtra("price", price);
            i.putExtra("total", total);
            i.putExtra("payment_mode", mode);
            startActivity(i);
        };

        btnCard.setOnClickListener(payClick);
        btnUpi.setOnClickListener(payClick);
        btnCash.setOnClickListener(payClick);
    }

    private void calculateTotal() {
        try {
            int p = Integer.parseInt(etPerson.getText().toString());
            double pr = Double.parseDouble(etPrice.getText().toString());
            tvTotal.setText(String.format("%.2f", (p * pr)));
        } catch (Exception e) {
            tvTotal.setText("00.00");
        }
    }
}
