import java.io.*;
import java.util.*;
abstract class Room {
    protected int roomNumber;
    protected double pricePerNight;

    public Room(int roomNumber, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
    }

    public double calculatePrice(int duration) {
        return pricePerNight * duration;
    }

    public abstract void displayRoomDetails();
}

class Regular extends Room {
    String category;

    public Regular(int roomNumber, double pricePerNight, String category) {
        super(roomNumber, pricePerNight);
        this.category = category;
    }

    @Override
    public void displayRoomDetails() {
        System.out.println("Regular Room #" + roomNumber);
        System.out.println("Category: " + category);
        System.out.println("Price/Night: RM" + pricePerNight);
    }
}

class Suite extends Room {
    private String suiteName;

    public Suite(int roomNumber, double pricePerNight, String suiteName) {
        super(roomNumber, pricePerNight);
        this.suiteName = suiteName;
    }

    public String getSuiteName() {
        return suiteName;
    }

    @Override
    public void displayRoomDetails() {
        System.out.println("Suite Room #" + roomNumber);
        System.out.println("Suite Type: " + suiteName);
        System.out.println("Price/Night: RM" + pricePerNight);
    }
}

class Customer {
    private String name;
    private String phone;
    private int stayDuration;

    public Customer(String name, String phone, int stayDuration) {
        this.name = name;
        this.phone = phone;
        this.stayDuration = stayDuration;
    }

    public int getStayDuration() {
        return stayDuration;
    }

    public void setStayDuration(int stayDuration) {
        this.stayDuration = stayDuration;
    }

    public String getName() {
        return name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void displayCustomer() {
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Stay Duration: " + stayDuration + " nights");
    }
}

class Booking {
    private Customer customer;
    private Room room;
    private boolean checkedOut;

    public Booking(Customer customer, Room room) {
        this.customer = customer;
        this.room = room;
        this.checkedOut = false;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }

    public boolean isCheckedOut() {
        return checkedOut;
    }

    public void checkOut() {
        this.checkedOut = true;
    }
}