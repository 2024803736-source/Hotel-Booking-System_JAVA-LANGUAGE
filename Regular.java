public class Regular extends Room {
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
