
public class Shelter {
    private String name;
    private String location;
    private int petCount;

    public Shelter(String name, String location, int petCount) {
        this.name = name;
        this.location = location;
        this.petCount = petCount;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getPetCount() {
        return petCount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setPetCount(int petCount) {
        this.petCount = petCount;
    }

    public void displayInfo() {
        System.out.println("Shelter: " + name);
        System.out.println("Location: " + location);
        System.out.println("Number of pets: " + petCount);
    }
}