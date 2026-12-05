package SuperClass;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.*;

public class Object {
    String type = "misc";
    String name;
    double currentPrice;
    double volatility;
    double chanceToIncrease;
    Random r = new Random();

    Object (String type, String name, double currentPrice, double volatility, double chanceToIncrease) {
        this.type = type;
        this.name = name;
        this.currentPrice = currentPrice;
        this.volatility = volatility;
        this.chanceToIncrease = chanceToIncrease;
    }

    Object (String type, String name, double currentPrice) {
        this.type = type;
        this.name = name;
        this.currentPrice = currentPrice;
        this.volatility = r.nextDouble()*100;
        this.chanceToIncrease = r.nextInt(101)-50;
    }

    void change (long day) {
        if (shouldChange(day)) {
            double randomChange = (r.nextDouble() * volatility)/100;
            boolean increased = r.nextDouble() <= (chanceToIncrease+50.0)/100;
            if (increased) {
                this.currentPrice += randomChange * this.currentPrice;
                //System.out.println(randomChange * this.currentPrice + " " + increased);
            } else {
                this.currentPrice -= randomChange * this.currentPrice/2;
                //System.out.println(randomChange * this.currentPrice/2 + " " + increased);
            }
        }
        bigJump();
    }
    boolean shouldChange(long day) {
        return day % 31 == 0;
    }
    void bigJump () {
        double randomNumber = r.nextDouble()*1000;
        if (randomNumber <= volatility/10.0) {
            this.currentPrice /= 2;
        } else if (randomNumber >= (1000-volatility/10.0)) {
            this.currentPrice *= 2;
        }
    }
    public String toString() {
        DecimalFormat df = new DecimalFormat("0.00");
        df.setRoundingMode(RoundingMode.DOWN); 
        return name + ": $" + df.format(currentPrice);
    }
}

class stock extends Object {
    String code;
    stock(String name, String code, double currentPrice, double volatility, double chanceToIncrease) {
        super("stock", name, currentPrice, volatility, chanceToIncrease);
        this.code = code;
    }
    stock(String name, String code, double currentPrice) {
        super("stock", name, currentPrice);
        this.code = code;
    }

    @Override
    boolean shouldChange(long day) {
        return day % 2 == 0;
    }
}

class pennyStock extends stock {
    pennyStock(String name, String code, double currentPrice, double volatility, double chanceToIncrease) {
        super(name, code, currentPrice, volatility, chanceToIncrease);
    }
    pennyStock(String name, String code, double currentPrice) {
        super(name, code, currentPrice);
    }

    @Override
    boolean shouldChange(long day) {
        return true;
    }
}

class fullCompany extends stock {
    fullCompany(String name, String code, double currentPrice, double volatility, double chanceToIncrease) {
        super(name, code, currentPrice, volatility, chanceToIncrease);
    }
    fullCompany(String name, String code, double currentPrice) {
        super(name, code, currentPrice);
    }

    @Override
    boolean shouldChange(long day) {
        return day % 7 == 0;
    }
}


class sportsTeam extends Object {
    sportsTeam(String name, double currentPrice, double volatility, double chanceToIncrease) {
        super("sportsTeam", name, currentPrice, volatility, chanceToIncrease);
    }
    sportsTeam(String name, double currentPrice) {
        super("sportsTeam", name, currentPrice);
    }

    @Override
    boolean shouldChange(long day) {
        return day % 14 == 0;
    }

}

class housing extends Object {
    housing(String name, double currentPrice, double volatility, double chanceToIncrease) {
        super("house", name, currentPrice, volatility, chanceToIncrease);
    }
    housing(String name, double currentPrice) {
        super("house", name, currentPrice);
    }

    @Override
    boolean shouldChange(long day) {
        return day % 60 == 0;
    }

}