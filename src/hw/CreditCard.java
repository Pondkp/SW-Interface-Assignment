package hw;

public class CreditCard implements Measurable, Comparable<CreditCard> {

    private double balance; // ยอดใช้จ่าย
    private String name;

    //----[Constructor]----//
    public CreditCard(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    //----[Getter]----//
    public double getBalance() {
        return balance;
    }
    public String getName() {
        return name;
    }

    @Override
    public double getValue() {
        return balance;
    }

    @Override
    public int compareTo(CreditCard other) {
        return Double.compare(this.balance, other.balance);
    }

    @Override
    public String toString() {
        return name + ": " + balance;
    }


    //----[Method]----//

}