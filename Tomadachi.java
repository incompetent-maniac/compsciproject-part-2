import java.util.Scanner;

public class Tomadachi
{
    public static int health = 100;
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

        if (nameInput.equals(" "))
        {
            nameInput = "Verity";
            System.out.println("Due to your indescisiveness, your pet has now been named Verity!");
        }

        while (true)
        {
            System.out.println("Do an action with " + nameInput + ".");
            System.out.println("1. Feed");
            System.out.println("2. Play");
            System.out.println("3. Sleep");
            System.out.println("4. Commit a crime");
            System.out.println("5. Go to a shop");
            System.out.println("6. Leave " + nameInput + " alone");
            System.out.println("7. Sacrifice " + nameInput);
            System.out.println("8. Check stats");
            System.out.println("9. Exit");
            int input = inputScanner.nextInt();

            if (input == 1)
            {
                System.out.println("How much food do you wanna feed " + nameInput + "?");
                int amount = inputScanner.nextInt();

                if (amount <= 0)
                {
                    System.out.println("The food amount must be greater than zero.");
                    continue;
                }

                if (amount > stockpileFood)
                {
                    System.out.println("You don't have enough food.");
                    continue;
                }
                else
                {
                    Food foodAccess = new Food();
                    hunger = foodAccess.feed(hunger, amount);
                    System.out.println(nameInput + "'s current hunger is at " + hunger);
                }
            }
            else if (input == 2)
            {
                Play playAccess = new Play();
                energy = playAccess.playing(energy);
                System.out.println(nameInput + "'s current energy is at " + energy);
            }
            else if (input == 3)
            {
                Sleep sleepAccess = new Sleep();
                energy = sleepAccess.sleeping(energy);
                System.out.println(nameInput + " has rested! Current energy is at " + energy);
            }
            else if (input == 4)
            {
                Robbery robberyAccess = new Robbery();
                robberyAccess.commitRobbery(nameInput);
            }
            else if (input == 5)
            {
                Shop shopAccess = new Shop(money);
                money = shopAccess.visitShop(inputScanner);
            }
            else if (input == 6)
            {
                Alone alone = new Alone();
                patience = alone.abandon();
                System.out.println(nameInput + "'s current patience is at " + patience
                    + "\n It is not recommended to let " + nameInput + " patience reach zero.");
            }
            else if (input == 7)
            {
                if (candles == true && lighter == true && chalk == true)
                {
                    Sacrifice sacrifice = new Sacrifice();
                    sacrifice.performSacrifice(nameInput);
                }
                else
                {
                    System.out.println("You have not obtained the items needed to sacrifice "
                        + nameInput + ".");
                }
            }
            else if (input == 8)
            {
                System.out.println(nameInput + "'s current stats:");
                System.out.println("Health: " + health);
                System.out.println("Hunger: " + hunger);
                System.out.println("Patience: " + patience);
                System.out.println("Money: " + money);
                System.out.println("Energy: " + energy);
                System.out.println("Food Stockpile: " + stockpileFood);
                // soo like i kinda forgot the toString method but oh well! too late to change it now
            }
            else if (input == 9)
            {
                break;
            }
            else
            {
                System.out.println("Please choose an option from 1 to 9.");
                continue;
            }

            patience--;
            hunger -= 5;

            if (patience <= 0)
            {
                System.out.println(nameInput + " is fed up with you and will now leave you.");
                //
            }

            if (hunger <= 0)
            {
                System.out.println(nameInput + " has starved to death.");
                //
            }

            if (health <= 0)
            {
                System.out.println(nameInput + " has died due to neglect.");
                break;
            }

            if (energy <= 0)
            {
                System.out.println(nameInput + " can no longer do any more actions due to exhaustion and has died.");
                break;
            }

            if (money <= 0)
            {
                System.out.println("You ran out of money! Please get more money if you want to feed "
                    + nameInput + ".");
            }
        }
    }
}

// was gonna create a FNAF-styled minigame once patience or hunger reaches zero, but i procrastinated on it and didnt decide to do it
// maybe later but im running on a time crunch with the project due in like a few hours from now

class Food
{
    public int feed(int hunger, int amount)
    {
        Tomadachi.stockpileFood -= amount;
        hunger += (amount * 10);

        if (hunger > 100)
        {
            hunger = 100;
        }

        return hunger;
    }
}

class Play
{
    public int playing(int energy)
    {
        int hurtModifier = (int) (Math.random() * (20 - 1 + 1) + 1);

        if (hurtModifier == 1)
        {
            Tomadachi.health -= 10;
            System.out.println("You tripped and got hurt! And so did your pet!");
        }

        energy += 10;

        if (energy > 100)
        {
            energy = 100;
        }

        return energy;
    }
}

class Sleep
{
    public int sleeping(int energy)
    {
        energy += 20;

        if (energy > 100)
        {
            energy = 100;
        }

        return energy;
    }
}

class Robbery
{
    public void commitRobbery(String nameInput)
    {
        Tomadachi.energy -= 10;
        int risk = (int) (Math.random() * (20 - 1 + 1) + 1);

        if (risk == 1)
        {
            Tomadachi.money -= 25;
            System.out.println("The feds got you! Time to pay fines! (Fine is $25 dollars)");
            return;
        }

        if (risk <= 5 && risk >= 2)
        {
            Tomadachi.money += 10;
            System.out.println("You stole a random stranger's wallet! They had 10 bucks.");
            return;
        }

        if (risk <= 14 && risk >= 6)
        {
            Tomadachi.money += 25;
            System.out.println(nameInput + " threatened a cashier! The mininum wage employee gave you 25 bucks!");
            return;
        }

        if (risk <= 19 && risk >= 15)
        {
            Tomadachi.money += 40;
            System.out.println(nameInput + " broke into a random stranger's house and stole 40 bucks in goods!");
            return;
        }

        if (risk == 20)
        {
            Tomadachi.money += 500;
            System.out.println(nameInput + " robbed a bank and stole 500 bucks!");
            return;
        }
    }
}

class Shop
{
    private int money;

    Shop(int money)
    {
        this.money = money;
    }

    public int visitShop(Scanner inputScanner)
    {
        boolean shopping = true;

        while (shopping)
        {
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

            if (choice == 1)
            {
                System.out.println("How many units of food do you want to buy?");
                int amount = inputScanner.nextInt();
                int cost = amount * 5;

                if (money >= cost)
                {
                    Tomadachi.stockpileFood += amount;
                    money -= cost;
                }
                else
                {
                    System.out.println("You don't have enough money.");
                }
            }
            else if (choice == 2)
            {
                if (money >= 10)
                {
                    Tomadachi.flashlight = true;
                    money -= 10;
                }
                else
                {
                    System.out.println("You don't have enough money.");
                }
            }
            else if (choice == 3)
            {
                if (money >= 50)
                {
                    Tomadachi.keys = true;
                    money -= 50;
                }
                else
                {
                    System.out.println("You don't have enough money.");
                }
            }
            else if (choice == 4)
            {
                if (money >= 250)
                {
                    Tomadachi.gun = true;
                    money -= 250;
                }
                else
                {
                    System.out.println("You don't have enough money.");
                }
            }

            if (choice == 5)
            {
                if (money >= 50)
                {
                    Tomadachi.candles = true;
                    money -= 50;
                }
                else
                {
                    System.out.println("You don't have enough money.");
                }
            }
            else if (choice == 6)
            {
                if (money >= 30)
                {
                    Tomadachi.lighter = true;
                    money -= 30;
                }
                else
                {
                    System.out.println("You don't have enough money.");
                }
            }
            else if (choice == 7)
            {
                if (money >= 5)
                {
                    Tomadachi.chalk = true;
                    money -= 5;
                }
                else
                {
                    System.out.println("You don't have enough money.");
                }
            }
            else if (choice == 8)
            {
                shopping = false;
            }
            else if (choice > 8)
            {
                System.out.println("Invalid choice. Please select a valid option.");
            }
            else if (choice < 1)
            {
                System.out.println("Invalid choice. Please select a valid option.");
            }
        }

        return this.money;
    }
}

class Alone
{
    public int abandon()
    {
        System.out.println("You left your Tomagotchi alone, for one hour.");
        Tomadachi.patience -= 10;
        return Tomadachi.patience;
    }
}

class Sacrifice
{
    public void performSacrifice(String nameInput)
    {
        System.out.println("You have sacrificed " + nameInput + ".");
        Tomadachi.health -= 100;
        Tomadachi.money += 1000000;
        System.out.println("A wooden man shows up to your door, baseball bat in hand, and hands you a $1,000,000 briefcase and leaves with "
            + nameInput + "'s corpse.");
    }
}
