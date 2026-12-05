package Game;
import java.util.*;

public class ErrorCheck {
    
    public static int nextInt(Scanner input) {
        // gets next number if it is an int; otherwise, it restarts the function
        if (!input.hasNextInt()) {
            System.out.println("Stop Fooling Around and Enter a Real Number");
            input.nextLine();
            return nextInt(input);

        } else {
            return input.nextInt();
        }
    }

    public int nextInt1(Scanner input) {
        // gets next number if it is an int; otherwise, it restarts the function
        if (!input.hasNextInt()) {
            System.out.println("Stop Fooling Around and Enter a Real Number");
            input.nextLine();
            return nextInt(input);

        } else {
            return input.nextInt();
        }
    }

    public char nextChar(Scanner input) {
        if (!input.hasNext()) {
            input.nextLine();
            return nextChar(input);
        }
        return input.next().charAt(0);
    }

}
