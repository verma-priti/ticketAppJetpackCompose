package com.example.ticketappdemo.model;


public class TicketModel {
    public int ticketId;
    public String date;
    public String time;
    public String userId;
    public double unitPrice;
    public int unit;
    public double totalPrice;
    public String paymentMode;
    public String status;
    public String serialNo;

    public TicketModel(int ticketId, String date, String time, String userId, double unitPrice, int unit, double totalPrice, String paymentMode, String status, String serialNo) {
        this.ticketId = ticketId;
        this.date = date;
        this.time = time;
        this.userId = userId;
        this.unitPrice = unitPrice;
        this.unit = unit;
        this.totalPrice = totalPrice;
        this.paymentMode = paymentMode;
        this.status = status;
        this.serialNo = serialNo;
    }
}