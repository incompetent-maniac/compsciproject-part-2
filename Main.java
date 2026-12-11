import java.util.Scanner;

public class Main {
    static int health = 100;
    public static int hunger = 100;
    public static int patience = 100;
    public static int money = 10;
    public static int energy = 100;
    public static int stockpileFood = 5;
    public static boolean flashlight = false;
    public static boolean keys = false;
    public static boolean gun = false;
    public static boolean candles = false;
    public static boolean lighter = false;
    public static boolean chalk = false;
    public static void main(String[] args)
    {
        Scanner inputScanner = new Scanner(System.in);
        System.out.println("Name your Tomagotchi: ");
        String nameInput = inputScanner.nextLine();
        if (nameInput.equals(" ")) {
            nameInput = "Verity";
            System.out.println("Due to your indescisiveness, your pet has now been named Verity!"); }
        while (true) {
            System.out.println("Do an action with "+ nameInput + ".");
            System.out.println("1. Feed");
            System.out.println("2. Play");
            System.out.println("3. Sleep");
            System.out.println("4. Commit a crime");
            System.out.println("5. Go to a shop");
            System.out.println("6. Leave "+ nameInput + " alone");
            System.out.println("7. Sacrifice " + nameInput);
            System.out.println("8. Check stats");
            System.out.println("9. Exit");
            int input = inputScanner.nextInt();
            if (input == 1) {
                System.out.println("How much food do you wanna feed " + nameInput + "?");
                int amount = inputScanner.nextInt();
                if (amount <= 0) {
                    System.out.println("The food amount must be greater than zero.");
                    continue;
                }
                if (amount > stockpileFood) {
                    System.out.println("You don't have enough food.");
                    continue;
                }
                else {
                    Food foodAccess = new Food();
                    hunger = foodAccess.feed(hunger, amount);
                    System.out.println(nameInput + "'s current hunger is at " + hunger);
                }
            }
            else if (input == 2) {
                Play playAccess = new Play();
                energy = playAccess.playing(energy);
                System.out.println(nameInput + "'s current energy is at " + energy);
            }
            else if (input == 3) {
                Sleep sleepAccess = new Sleep();
                energy = sleepAccess.sleeping(energy);
                System.out.println(nameInput + " has rested! Current energy is at " + energy);
            }
            else if (input == 4) {
                Robbery robberyAccess = new Robbery();
                robberyAccess.commitRobbery(nameInput);
            }
            else if (input == 5) {
                Shop shopAccess = new Shop(money);
                money = shopAccess.visitShop(inputScanner);
            }
            else if (input == 6) {
                Alone alone = new Alone();
                patience = alone.abandon();
                System.out.println(nameInput + "'s current patience is at " + patience + "\n It is not recommended to let " + nameInput + " patience reach zero.");
            }
            else if (input == 7) {
                if (candles == true && lighter == true && chalk == true) {
                    Sacrifice sacrifice = new Sacrifice();
                    sacrifice.performSacrifice(nameInput);
                }
                else {
                    System.out.println("You have not obtained the items needed to sacrifice " + nameInput + ".");
                }
            }
            else if (input == 8) {
                System.out.println(nameInput + "'s current stats:");
                System.out.println("Health: " + health);
                System.out.println("Hunger: " + hunger);
                System.out.println("Patience: " + patience);
                System.out.println("Money: " + money);
                System.out.println("Energy: " + energy);
                System.out.println("Food Stockpile: " + stockpileFood);
            }
            else if (input == 9) {
                break;
            }
            else {
                System.out.println("Please choose an option from 1 to 9.");
                continue;
                }
                patience--;
                hunger -= 5;
                if (patience <= 0) {
                    System.out.println(nameInput + " is fed up with you and will now hunt you down.");
//                  really scary code ascii fnaf here
                }
                if (hunger <= 0) {
                    System.out.println(nameInput + " is fed up with you and will now hunt you down.");
//                  really scary code ascii fnaf here                
                }
                if (health <= 0) {
                    System.out.println(nameInput + " has died due to neglect.");
                    break;
                }
                if (energy <= 0) {
                    System.out.println(nameInput + " can no longer do any more actions due to exhaustion and has died.");
                    break;
                }
                if (money <= 0) {
                    System.out.println("You ran out of money! Please get more money if you want to feed " + nameInput + ".");
            }
        }
    }
}