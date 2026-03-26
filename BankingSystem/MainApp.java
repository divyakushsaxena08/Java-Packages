import com.bank.util.*;

public class MainApp {
    public static void main(String[] args) {
        InterestCalculator i = new InterestCalculator();

        System.out.println("SI: " + i.calculateSI(1000, 5, 2));
        System.out.println("CI: " + i.calculateCI(1000, 5, 2));
    }
}