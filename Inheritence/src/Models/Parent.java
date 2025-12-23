package Models;

public class Parent extends GParent{
    public String house;
    private int BankBalance;

    public Parent(String house, int bankBalance, String caste) {
        super(caste);
        this.house = house;
        BankBalance = bankBalance;
    }
}