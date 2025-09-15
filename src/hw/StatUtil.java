package hw;

public class StatUtil {

    public static int countNegative(Measurable[] items) {
        int count = 0;

        for (Measurable m : items) {
            if (m.getValue() < 0) {
                count++;
            }
        }

        return count;
    }

}