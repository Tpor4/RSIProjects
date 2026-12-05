package SuperClass;

import java.util.*;

import java.awt.*;
import java.awt.event.MouseListener;

import javax.swing.*;
import Game.*;

public class Store extends JPanel implements GameWriteable {
    static FleaMarket game = new FleaMarket(100000000.0, 10000000000000.0);
    static Store panel;
    static JFrame frame;
    ErrorCheck e = new ErrorCheck();
    public Store(boolean i) {

    }
    Store () {

        frame = new JFrame("Fun App");
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.add(this);
        
        frame.setSize(500,500);
        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        // ignore this part
        super.paintComponent(g);
        // draw
        //g.fillRect(50, 50, 50, 50);
        g.drawString("Welcome to the store (left is buy right is sell)", 150, 25);
        g.drawString("Day: " + game.day, 150, 45);
        g.drawString("Current Money: " + game.money + " Target: $" + game.target, 150, 65);
        int x = 50;
        int y = 100;
        for (Object i: game.items.keySet()) {
            g.drawString(i + " ", x, y);
            g.drawRect(x, y+15, 30, 20);
            g.drawRect(x+ 60, y+ 15, 30,20);
            g.drawString(game.items.get(i).get(0) + "", x, y+30);
            g.drawString(game.items.get(i).get(1) + "", x+60, y+30);
            x += 200;
            if (x > 300) {
                x = 50;
                y+= 50;
            }
        }
        //g.drawRect(x, y+15, 30, 20);
        //g.drawString("Quit", x, y+30);
        panel.addMouseListener(new MouseListener() { 
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int x1 = e.getX();
                int y1 = e.getY();
                Iterator<Object> entry = game.items.keySet().iterator();
                Object key = entry.next();
                if (y1 >= 115 && y1 <= 135) {
                    if (x1 >= 50 && x1 <= 80) {
                        game.buyItem(key, 1);
                    } else if (x1 >= 110 && x1 <= 140) {
                        game.sellItem(key, 1);
                    }
                }
                key = entry.next();
                if (y1 >= 115 && y1 <= 135) {
                    if (x1 >= 250 && x1 <= 280) {
                        game.buyItem(key, 1);
                    } else if (x1 >= 310 && x1 <= 340) {
                        game.sellItem(key, 1);
                    }
                }
                key = entry.next();
                if (y1 >= 165 && y1 <= 185) {
                    if (x1 >= 50 && x1 <= 80) {
                        game.buyItem(key, 1);
                    } else if (x1 >= 110 && x1 <= 140) {
                        game.sellItem(key, 1);
                    }
                }
                key = entry.next();
                if (y1 >= 165 && y1 <= 185) {
                    if (x1 >= 250 && x1 <= 280) {
                        game.buyItem(key, 1);
                    } else if (x1 >= 310 && x1 <= 340) {
                        game.sellItem(key, 1);
                    }
                }
                key = entry.next();
                if (y1 >= 215 && y1 <= 235) {
                    if (x1 >= 50 && x1 <= 80) {
                        game.buyItem(key, 1);
                    } else if (x1 >= 110 && x1 <= 140) {
                        game.sellItem(key, 1);
                    }
                }
                key = entry.next();
                if (y1 >= 215 && y1 <= 235) {
                    if (x1 >= 250 && x1 <= 280) {
                        game.buyItem(key, 1);
                    } else if (x1 >= 310 && x1 <= 340) {
                        game.sellItem(key, 1);
                    }
                }
                key = entry.next();
                if (y1 >= 265 && y1 <= 285) {
                    if (x1 >= 50 && x1 <= 80) {
                        game.buyItem(key, 1);
                    } else if (x1 >= 110 && x1 <= 140) {
                        game.sellItem(key, 1);
                    }
                }
                key = entry.next();
                if (y1 >= 265 && y1 <= 285) {
                    if (x1 >= 250 && x1 <= 280) {
                        game.buyItem(key, 1);
                    } else if (x1 >= 310 && x1 <= 340) {
                        game.sellItem(key, 1);
                    }
                }
                key = entry.next();
                if (y1 >= 315 && y1 <= 335) {
                    if (x1 >= 50 && x1 <= 80) {
                        game.buyItem(key, 1);
                    } else if (x1 >= 110 && x1 <= 140) {
                        game.sellItem(key, 1);
                    }
                }
                key = entry.next();
                if (y1 >= 315 && y1 <= 335) {
                    if (x1 >= 250 && x1 <= 280) {
                        game.buyItem(key, 1);
                    } else if (x1 >= 310 && x1 <= 340) {
                        game.sellItem(key, 1);
                    }
                }
                //System.out.println(y1);
                frame.dispose();
                game.nextDay(1);
                panel = new Store();
                //game.nextDay(1);
            }
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                
                
            }
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                
            }
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
            }


        });
    }


    @Override
    public String getGameName() {
        return "SuperStore";
    }

    @Override
    public void play() {
        panel  = new Store();
        stock AAPL = new stock("Apple", "AAPL", 245.37, 1,  1.0);
        pennyStock VVIB = new pennyStock("Vital Vibe", "VVIB", 2.63, 80, -5);
        stock NVDA = new stock("Nvidia", "NVDA", 139.72, 30, 0);
        stock MSFT = new stock("Microsoft", "MSFT", 416.87, 20, 1);
        pennyStock INNX = new pennyStock("Innovanix", "INNX", 0.93, 90, 6);
        pennyStock ARES = new pennyStock("Aresia", "ARES", 1.1, 93, -1);
        fullCompany trashten = new fullCompany("Trashten", "TSTN", 1000000, 61, 10);
        fullCompany UCRN = new fullCompany("Unicorn inc.", "UCRN", 40000, 42, -50);
        sportsTeam BHAFC = new sportsTeam("BHAFC", 5880000000.0, 31, 50);
        housing Empire = new housing("Empire State Building", 1700000000.0, 1, 0);
        game.addItem(AAPL, 100);
        game.addItem(VVIB, 1000);
        game.addItem(NVDA, 100);
        game.addItem(MSFT, 100);
        game.addItem(INNX, 1000);
        game.addItem(ARES, 1000);
        game.addItem(trashten, 1);
        game.addItem(UCRN, 1);
        game.addItem(BHAFC, 1);
        game.addItem(Empire, 1);
        Scanner input = new Scanner(System.in);
        panel.paintComponent(panel.getGraphics());
        // Terminal
        while(!game.isGameOver()) {
            System.out.println("Day " + game.day);
            System.out.println(game);
            System.out.println("Would you like to buy anything?");
            
            int num = e.nextInt1(input);
            if (num != 0) {
                System.out.println("How many will you buy?");
                int amount = e.nextInt1(input);
                for (Object o : game.items.keySet()) {
                    if (game.items.get(o).get(2) == num) {
                        game.buyItem(o, amount);
                    }
                }
            }
            if (num == -1) {
                break;
            }
            System.out.println("Would you like to sell anything?");
            num = e.nextInt1(input);
            if (num != 0) {
                System.out.println("How many will you sell?");
                int amount = e.nextInt1(input);
                for (Object o : game.items.keySet()) {
                    if (game.items.get(o).get(2) == num) {
                        game.sellItem(o, amount);
                    }
                }
            }
            System.out.println("How many days should we skip? Put -1 to quit");
            int days = e.nextInt1(input);
            if (days < 0) {
                break;
            }
            game.nextDay(days);
        }
        System.out.println("Game Over. You won. You ended with " + game.money + " dollars.");
    }

    @Override
    public String getScore() {
        return Double.toString(game.money);
    }

    @Override
    public boolean isHighScore(String score, String currentHighScore) {
        return Double.valueOf(score) > Double.valueOf(currentHighScore);
    }
}
