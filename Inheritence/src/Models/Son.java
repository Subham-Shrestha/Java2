package Models;

public class Son extends Parent{
    public String name;

    public Son(String house, int bankBalance, String caste, String name) {
        super(house, bankBalance, caste);
        this.name = name;
    }
}
