package hw;

public class SortMainTest {

    public static void main(String[] args) {
        Sensor[] sensors = {
                new Sensor(1, -20),
                new Sensor(2, 32),
                new Sensor(3, -15)
        };

        CreditCard[] cards = {
                new CreditCard("Emma", 300),
                new CreditCard("Chris", 100),
                new CreditCard("Joey", -50)
        };

        //--Sort sensors by temperature--//
        SortUtil.sort(sensors);
        for (Sensor s : sensors) {
            System.out.println(s);
        }

        System.out.println("\n");

        //--Sort cards by balance--//
        SortUtil.sort(cards);
        for (CreditCard c : cards) {
            System.out.println(c);
        }
    }

}
