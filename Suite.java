public class Suite extends Room {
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
