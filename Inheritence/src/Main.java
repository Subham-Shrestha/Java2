import Models.GParent;
import Models.Son;
import Models.Parent;

public class Main {
    public static void main(String[] args) {

        Parent p1 = new Parent("Kathmandu", 324562, "Shrestha");
        System.out.println(p1.caste);

        Son s1 = new Son("Kathmandu", 1234421, "Shrestha", "Subham");
        System.out.println(s1.name);
        System.out.println(s1.caste);
    }
}