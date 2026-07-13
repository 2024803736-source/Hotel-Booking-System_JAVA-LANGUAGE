import java.io.*;
import java.util.*;

public class HotelBookingApp {
    static ArrayList<Booking> allBookings = new ArrayList<>();
    static HashMap<String, Suite> suiteRooms = new HashMap<>();
    static int[] regularRoomSlots = new int[10]; // 10 regular rooms
    static double totalRevenue = 0.0;

    public static void main(String[] args) {
        initializeSuites();
        loadBookings();

        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Hotel Booking System ---");
            System.out.println("1. Book a Room");
            System.out.println("2. View All Bookings");
            System.out.println("3. Update Booking");
            System.out.println("4. Remove/Check-Out Booking");
            System.out.println("5. Search Booking by Name");
            System.out.println("6. Show Revenue");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            String opt = input.nextLine();
            switch (opt) {
                case "1" -> bookRoom(input);
                case "2" -> viewAllBookings();
                case "3" -> updateBooking(input);
                case "4" -> removeOrCheckout(input);
                case "5" -> searchBooking(input);
                case "6" -> System.out.println("Total Revenue: RM" + totalRevenue);
                case "7" -> {
                    saveBookings();
                    System.out.println("Goodbye.");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    public static void initializeSuites() {
        suiteRooms.put("DELUXE", new Suite(105, 600, "Deluxe"));
        suiteRooms.put("EXECUTIVE", new Suite(102, 800, "Executive"));
        suiteRooms.put("HONEYMOON", new Suite(103, 900, "Honeymoon"));
        suiteRooms.put("PENTHOUSE", new Suite(101, 2000, "Penthouse"));
        suiteRooms.put("ROYAL", new Suite(104, 3000, "Royal"));
    }

    public static void bookRoom(Scanner input) {
        int numRooms;
        while (true) {
            System.out.print("How many rooms would you like to book? (0 to cancel): ");
            try {
                numRooms = Integer.parseInt(input.nextLine().trim());
                if (numRooms >= 0) break;
                System.out.println("Please enter a positive number.");
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        if (numRooms == 0) {
            System.out.println("Booking canceled.");
            return;
        }

        for (int roomCount = 1; roomCount <= numRooms; roomCount++) {
            System.out.println("\nBooking room " + roomCount + " of " + numRooms);

            System.out.print("Enter customer name: ");
            String name = input.nextLine().trim();

            String phone;
            while (true) {
                System.out.print("Enter phone number: ");
                phone = input.nextLine().trim();
                if (phone.matches("\\d+")) break;
                System.out.println("Phone must be digits only.");
            }

            int nights;
            while (true) {
                System.out.print("Stay duration (nights): ");
                try {
                    nights = Integer.parseInt(input.nextLine().trim());
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input.");
                }
            }

            Customer cust = new Customer(name, phone, nights);

            System.out.println("Available Suites:");
            for (String s : suiteRooms.keySet()) {
                if (suiteRooms.get(s) != null) {
                    Suite room = suiteRooms.get(s);
                    System.out.println("- " + s + ": RM" + room.pricePerNight);
                }
            }

            int regularAvailable = 0;
            for (int i : regularRoomSlots) if (i == 0) regularAvailable++;
            System.out.println("Available Regular Rooms: " + regularAvailable);

            String type;
            while (true) {
                System.out.print("Choose room type (Regular/Suite): ");
                type = input.nextLine().toLowerCase();
                if (type.equals("regular") || type.equals("suite")) break;
                System.out.println("Invalid room type.");
            }

            if (type.equals("regular")) {
                if (regularAvailable == 0) {
                    System.out.println("No regular rooms left.");
                    return;
                }

                double budget;
                while (true) {
                    System.out.print("Enter your budget: ");
                    try {
                        budget = Double.parseDouble(input.nextLine().trim());
                        break;
                    } catch (Exception e) {
                        System.out.println("Invalid number.");
                    }
                }

                String cat;
                double price;
                if (budget >= 1000) {
                    cat = "Premium Comfort"; price = 1000;
                } else if (budget >= 800) {
                    cat = "Midrange Stay"; price = 800;
                } else if (budget >= 500) {
                    cat = "Budget-Friendly"; price = 500;
                } else if (budget >= 300) {
                    cat = "Economy Stay"; price = 300;
                } else {
                    System.out.println("Minimum budget is RM300.");
                    return;
                }

                for (int i = 0; i < regularRoomSlots.length; i++) {
                    if (regularRoomSlots[i] == 0) {
                        regularRoomSlots[i] = 1;
                        Regular r = new Regular(200 + i, price, cat);
                        allBookings.add(new Booking(cust, r));
                        System.out.println("Room booked.");
                        break;
                    }
                }

            } else if (type.equals("suite")) {
                while (true) {
                    System.out.print("Enter suite type: ");
                    String stype = input.nextLine().toUpperCase();
                    if (!suiteRooms.containsKey(stype)) {
                        System.out.println("Invalid suite type.");
                    } else if (suiteRooms.get(stype) == null) {
                        System.out.println("That suite is not available.");
                    } else {
                        Suite s = suiteRooms.get(stype);
                        suiteRooms.put(stype, null);
                        allBookings.add(new Booking(cust, s));
                        System.out.println("Suite booked.");
                        break;
                    }
                }
            }
        }
    }

    public static void viewAllBookings() {
        if (allBookings.isEmpty()) {
            System.out.println("No bookings.");
            return;
        }

        int i = 1;
        for (Booking b : allBookings) {
            System.out.println("\nBooking #" + i++);
            b.getCustomer().displayCustomer();
            b.getRoom().displayRoomDetails();
            System.out.println("Checked out: " + (b.isCheckedOut() ? "Yes" : "No"));
        }
    }

    public static void updateBooking(Scanner input) {
        System.out.print("Do you want to proceed with updating a booking? (yes/no): ");
        String confirm = input.nextLine().toLowerCase();
        if (!confirm.equals("yes")) {
            System.out.println("Update canceled.");
            return;
        }

        viewAllBookings();
        if (allBookings.isEmpty()) return;

        int index;
        while (true) {
            System.out.print("Booking number to update (0 to cancel): ");
            try {
                index = Integer.parseInt(input.nextLine().trim()) - 1;
                if (index == -1) {
                    System.out.println("Update canceled.");
                    return;
                }
                if (index >= 0 && index < allBookings.size()) break;
            } catch (Exception e) {}
            System.out.println("Invalid number.");
        }

        Booking b = allBookings.get(index);

        System.out.print("Do you want to change the room? (yes/no): ");
        if (input.nextLine().equalsIgnoreCase("yes")) {
            Room old = b.getRoom();
            releaseRoom(old);
            allBookings.remove(index);
            bookRoom(input);
        } else {
            Customer c = b.getCustomer();
            System.out.print("Do you want to update the phone number? (yes/no): ");
            if (input.nextLine().equalsIgnoreCase("yes")) {
                System.out.print("New phone number: ");
                while (true) {
                    String newPhone = input.nextLine().trim();
                    if (newPhone.matches("\\d+")) {
                        c.setPhone(newPhone);
                        System.out.println("Phone number updated successfully.");
                        break;
                    } else {
                        System.out.println("Phone must be digits only. Please enter again:");
                    }
                }
            } else {
                System.out.println("No changes made.");
            }
        }
    }

    public static void removeOrCheckout(Scanner input) {
        viewAllBookings();
        if (allBookings.isEmpty()) return;

        int index;
        while (true) {
            System.out.print("Booking number: ");
            try {
                index = Integer.parseInt(input.nextLine().trim()) - 1;
                if (index >= 0 && index < allBookings.size()) break;
            } catch (Exception e) {}
            System.out.println("Invalid input.");
        }

        Booking b = allBookings.get(index);
        Room r = b.getRoom();

        System.out.print("Remove or checkout? ");
        String act = input.nextLine().toLowerCase();

        if (act.equals("remove")) {
            releaseRoom(r);
            allBookings.remove(index);
            System.out.println("Booking removed.");
        } else if (act.equals("checkout")) {
            b.checkOut();
            totalRevenue += r.calculatePrice(b.getCustomer().getStayDuration());
            releaseRoom(r);
            allBookings.remove(index);
            System.out.println("Checked out successfully.");
        } else {
            System.out.println("Action canceled.");
        }
    }

    public static void releaseRoom(Room r) {
        if (r instanceof Regular) {
            int index = r.roomNumber - 200;
            if (index >= 0 && index < regularRoomSlots.length) {
                regularRoomSlots[index] = 0;
            }
        } else if (r instanceof Suite) {
            Suite s = (Suite) r;
            suiteRooms.put(s.getSuiteName().toUpperCase(), s);
        }
    }

    public static void searchBooking(Scanner input) {
        System.out.print("Search by name: ");
        String name = input.nextLine().toLowerCase();
        boolean found = false;
        for (Booking b : allBookings) {
            if (b.getCustomer().getName().toLowerCase().contains(name)) {
                b.getCustomer().displayCustomer();
                b.getRoom().displayRoomDetails();
                System.out.println("----------------------");
                found = true;
            }
        }
        if (!found) System.out.println("No matches.");
    }

    public static void loadBookings() {
        File f = new File("bookings.txt");
        if (!f.exists()) return;

        try {
            Scanner sc = new Scanner(f);
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(";");
                if (parts.length != 6) continue;

                String name = parts[0];
                String phone = parts[1];
                int nights = Integer.parseInt(parts[2]);
                String type = parts[3];
                double price = Double.parseDouble(parts[4]);
                String extra = parts[5];

                Customer cust = new Customer(name, phone, nights);
                if (type.equals("Regular")) {
                    for (int i = 0; i < regularRoomSlots.length; i++) {
                        if (regularRoomSlots[i] == 0) {
                            regularRoomSlots[i] = 1;
                            allBookings.add(new Booking(cust, new Regular(200 + i, price, extra)));
                            break;
                        }
                    }
                } else {
                    Suite s = new Suite(100 + suiteRooms.size(), price, extra);
                    suiteRooms.put(extra.toUpperCase(), null);
                    allBookings.add(new Booking(cust, s));
                }
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Failed to load file.");
        }
    }

    public static void saveBookings() {
        try {
            PrintWriter pw = new PrintWriter("bookings.txt");
            for (Booking b : allBookings) {
                Customer c = b.getCustomer();
                Room r = b.getRoom();
                String type = r instanceof Suite ? "Suite" : "Regular";
                String extra = r instanceof Suite ? ((Suite) r).getSuiteName() : ((Regular) r).category;
                pw.println(c.getName() + ";" + c.getPhone() + ";" + c.getStayDuration() + ";" + type + ";" + r.pricePerNight + ";" + extra);
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }
}