import java.util.Scanner;
class Shop {
    private int money;

    Shop(int money) {
        this.money = money;
    }

    public int visitShop(Scanner inputScanner) {
        boolean shopping = true;
        while (shopping) {
        System.out.println("Hello! What would you want to buy?");
        System.out.println("1. Buy food (5 bucks each)");
        System.out.println("2. Buy a flashlight (10 dollars)");
        System.out.println("3. Buy copies of your house keys (50 dollars)");
        System.out.println("4. Buy a gun (250 dollars)");
        System.out.println("5. Buy candles (50 dollars)");
        System.out.println("6. Buy a lighter (30 dollars)");
        System.out.println("7. Buy chalk (5 dollars)");
        System.out.println("8. Exit shop");
        int choice = inputScanner.nextInt();
        if (choice == 1) {
            System.out.println("How many units of food do you want to buy?");
            int amount = inputScanner.nextInt();
            int cost = amount * 5;
            if (money >= cost) {
                Main.stockpileFood += amount;
                money -= cost;
            } else {
                System.out.println("You don't have enough money.");
            }
        }
        else if (choice == 2) {
            if (money >= 10) {
                Main.flashlight = true;
                money -= 10;
            } else {
                System.out.println("You don't have enough money.");
            }
        }
        else if (choice == 3) {
            if (money >= 50) {
                Main.keys = true;
                money -= 50;
            } else {
                System.out.println("You don't have enough money.");
            }
        }
        else if (choice == 4) {
            if (money >= 250) {
                Main.gun = true;
                money -= 250;
            } else {
                System.out.println("You don't have enough money.");
            }
        }
        if (choice == 5) {
            if (money >= 50) {
                Main.candles = true;
                money -= 50;
            } else {
                System.out.println("You don't have enough money.");
            }
        }
        else if (choice == 6) {
            if (money >= 30) {
                Main.lighter = true;
                money -= 30;
            } else {
                System.out.println("You don't have enough money.");
            }
        }
        else if (choice == 7) {
            if (money >= 5) {
                Main.chalk = true;
                money -= 5 ;
            } else {
                System.out.println("You don't have enough money.");
            }
        }
        else if (choice == 8) {
            shopping = false;
        }
        else if (choice > 8) {
            System.out.println("Invalid choice. Please select a valid option.");
        }
        else if (choice < 1) {
            System.out.println("Invalid choice. Please select a valid option.");
        }
        }
        return this.money;
    }
}
