package com.taxi.model;

public class Booking {
    private String pickup;
    private String drop;
    private String date;

    public Booking(String pickup, String drop, String date) {
        this.pickup = pickup;
        this.drop = drop;
        this.date = date;
    }

    public String getPickup() { return pickup; }
    public String getDrop() { return drop; }
    public String getDate() { return date; }
}