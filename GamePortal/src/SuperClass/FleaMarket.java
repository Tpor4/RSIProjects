package SuperClass;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.*;
public class FleaMarket {
    HashMap<Object, ArrayList<Integer>> items = new HashMap<Object, ArrayList<Integer>>();
    long day = 0;
    double money;
    double target;
    int numItems = 0;
    FleaMarket (double money, double target) {
        this.money = money;
        this.target = target;
    }

    void addItem (Object o, int i) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        numItems++;
        a.add(i);
        a.add(0);
        a.add(numItems);
        items.put(o, a);
    }

    void buyItem(Object o, int amount) {
        if (items.containsKey(o) && items.get(o).get(0) >= amount && money >= o.currentPrice * amount ) {
            ArrayList<Integer> a = new ArrayList<Integer>();
            a.add(items.get(o).get(0)-amount);
            a.add(items.get(o).get(1)+amount);
            a.add(items.get(o).get(2));
            items.put(o, a);
            money -= o.currentPrice * amount;
            DecimalFormat df = new DecimalFormat("0.00");
            df.setRoundingMode(RoundingMode.DOWN); 
            System.out.println("You bought " + amount + " " + o.name +  " for " + df.format(amount*o.currentPrice) + " dollars.");
        } else {
            System.out.println("Sorry You Can't Buy That Right Now");
        }
    }
    void sellItem(Object o, int amount) {
        if (items.containsKey(o) && items.get(o).get(1) >= amount) {
            ArrayList<Integer> a = new ArrayList<Integer>();
            a.add(items.get(o).get(0)+amount);
            a.add(items.get(o).get(1)-amount);
            a.add(items.get(o).get(2));
            items.put(o,a);
            money += o.currentPrice * amount;
            DecimalFormat df = new DecimalFormat("0.00");
            df.setRoundingMode(RoundingMode.DOWN); 
            System.out.println("You sold " + amount + " " + o.name +  " for " + df.format(amount*o.currentPrice) + " dollars.");
        } else {
            System.out.println("Sorry You Can't sell That Right Now");
        }
    }

    void nextDay(int howMany) {
        for (int i = 0; i < howMany; i++) {
            day++;
            for (Object o: items.keySet()) {
                o.change(day);
            }
        }

    }
    @Override
    public String toString() {
        String message = "You have " + this.money + " dollars. Here are your options \n";
        for (Object o: items.keySet()) {
            message += "[" + items.get(o).get(2) + "]" + " For the object " + o.name + " there are " + items.get(o).get(0) + " in the store and you have " + items.get(o).get(1) + ". The price is " + o.currentPrice + "\n";
        }
        return message;
    }

    boolean isGameOver() {
        return money >= target;
    }
}
