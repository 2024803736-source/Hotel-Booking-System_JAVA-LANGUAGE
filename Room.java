public abstract class Room {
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
