package com.example.ticketappdemo.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.ticketappdemo.R;
import com.example.ticketappdemo.model.TicketModel;

import java.util.List;

public class TicketsAdapter extends RecyclerView.Adapter<TicketsAdapter.ViewHolder> {

    List<TicketModel> list;

    public TicketsAdapter(List<TicketModel> list) {
        this.list = list;
    }

    @Override
    public TicketsAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ticket, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(TicketsAdapter.ViewHolder holder, int position) {
        TicketModel t = list.get(position);
        holder.tvId.setText(String.valueOf(t.ticketId));
        holder.tvDateTime.setText(t.date + " " + t.time);
        holder.tvUnit.setText(String.valueOf(t.unit));
        holder.tvUnitPrice.setText(String.format("%.2f", t.unitPrice));
        holder.tvTotal.setText(String.format("%.2f", t.totalPrice));
        holder.tvPayment.setText(t.paymentMode);
        holder.tvStatus.setText(t.status);
        holder.tvSerial.setText(t.serialNo);
        holder.tvUser.setText(t.userId);
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvId, tvDateTime, tvUnit, tvUnitPrice, tvTotal, tvPayment, tvStatus, tvSerial, tvUser;

        ViewHolder(View v) {
            super(v);
            tvId = v.findViewById(R.id.tvId);
            tvDateTime = v.findViewById(R.id.tvDateTime);
            tvUnit = v.findViewById(R.id.tvUnit);
            tvUnitPrice = v.findViewById(R.id.tvUnitPrice);
            tvTotal = v.findViewById(R.id.tvTotal);
            tvPayment = v.findViewById(R.id.tvPayment);
            tvStatus = v.findViewById(R.id.tvStatus);
            tvSerial = v.findViewById(R.id.tvSerial);
            tvUser = v.findViewById(R.id.tvUser);
        }
    }
}
