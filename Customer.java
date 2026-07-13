public class Customer {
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
