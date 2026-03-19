package com.example.ticketappdemo;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import com.example.ticketappdemo.adapter.TicketsAdapter;
import com.example.ticketappdemo.databaseDirectory.DatabaseHelper;
import com.example.ticketappdemo.model.TicketModel;


import java.util.List;

public class ListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TicketsAdapter adapter;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);
        recyclerView = findViewById(R.id.recyclerViewTickets);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        db = new DatabaseHelper(this);

        List<TicketModel> list = db.getAllTickets();
        if (list == null || list.isEmpty()) {
            Toast.makeText(this, "No records found", Toast.LENGTH_SHORT).show();
        }

        adapter = new TicketsAdapter(list);
        recyclerView.setAdapter(adapter);
    }
}