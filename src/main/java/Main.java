import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Введіть рядок:");
            if (sc.hasNextLine()) System.out.println(new FiniteStateMachine().recognize(sc.nextLine()));
        }
    }
}
