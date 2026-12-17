
public class Main {
    public static void main(String[] args) {

        Pet pet1 = new Pet("Luna", "Cat", 2);
        Pet pet2 = new Pet("Max", "Dog", 4);

        Adopter adopter = new Adopter("Alex", 21, "123456789");

        Shelter shelter = new Shelter("Happy Paws", "Astana", 15);

        System.out.println("=== PET ADOPTION PLATFORM ===");

        System.out.println("\nPet 1:");
        pet1.displayInfo();

        System.out.println("\nPet 2:");
        pet2.displayInfo();

        System.out.println("\nAdopter:");
        adopter.displayInfo();

        System.out.println("\nShelter:");
        shelter.displayInfo();

        System.out.println("\n=== PET COMPARISON ===");

        if (pet1.getAge() < pet2.getAge()) {
            System.out.println(pet1.getName() + " is younger than " + pet2.getName());
        } else if (pet1.getAge() > pet2.getAge()) {
            System.out.println(pet2.getName() + " is younger than " + pet1.getName());
        } else {
            System.out.println("Both pets are the same age.");
        }

        System.out.println("\n=== UPDATING SHELTER ===");

        shelter.setPetCount(14);
        System.out.println("Updated pet count: " + shelter.getPetCount());
    }
}