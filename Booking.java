public class Booking {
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
