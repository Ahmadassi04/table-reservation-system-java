package src;

import java.io.Serializable;

class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;
    private String customerName;
    private String date;
    private String time;
    private int numberOfPeople;

    public Reservation(String customerName, String date, String time, int numberOfPeople) {
        this.customerName = customerName;
        this.date = date;
        this.time = time;
        this.numberOfPeople = numberOfPeople;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setNumberOfPeople(int numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }
}