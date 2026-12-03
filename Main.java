<<<<<<< HEAD
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner name = new Scanner(System.in);
        Scanner action = new Scanner(System.in);
        int health = 100;
        int hunger = 100;
        int patience = 100;
        int money = 10;
        int energy = 100;
        System.out.println("Name your Tomagotchi: ");
        String nameInput = name.nextLine();
        if (nameInput.equals(" ")) {
            nameInput = "Verity";
            System.out.println("Due to your indescisiveness, your pet has now been named Verity!"); }
        else {
            System.out.println("Do an action with "+ nameInput + ".");
            System.out.println("1. Feed");
            System.out.println("2. Play");
            System.out.println("3. Sleep");
//          System.out.println("4. Ask a question");
//          System.out.println("5. Commit a crime");
//          System.out.println("6. Go to a shop");
//          System.out.println("7. Leave "+ nameInput + "alone");
//          System.out.println("8. Sacrifice " + nameInput);
//          System.out.println("9. Check stats");
            System.out.println("10. Exit");
            int input = action.nextInt();
            if (input == 1) {}
            else if (input == 2) {}
            else if (input == 3) {}
            else if (input == 4) {}
            else if (input == 5) {}
            else if (input == 6) {}
            else if (input == 7) {}
            else if (input == 8) {}
            else if (input == 9) {}
            else if (input == 10) {}
            else {
                System.out.println("We do only do numbers from 1-10)");
                System.out.println("Because I am lazy, I will direct you back to the menu, please rename your pet.");
                main(args);
            }
        }
    }
}

=======
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner name = new Scanner(System.in);
        Scanner action = new Scanner(System.in);
        int health = 100;
        int hunger = 100;
        int patience = 100;
        int money = 10;
        int energy = 100;
        System.out.println("Name your Tomagotchi: ");
        String nameInput = name.nextLine();
        if (nameInput.equals(" ")) {
            nameInput = "Verity";
            System.out.println("Due to your indescisiveness, your pet has now been named Verity!"); }
        else {
            System.out.println("Do an action with "+ nameInput + ".");
            System.out.println("1. Feed");
            System.out.println("2. Play");
            System.out.println("3. Sleep");
//          System.out.println("4. Ask a question");
//          System.out.println("5. Commit a crime");
//          System.out.println("6. Go to a shop");
//          System.out.println("7. Leave "+ nameInput + "alone");
//          System.out.println("8. Sacrifice " + nameInput);
//          System.out.println("9. Check stats");
            System.out.println("10. Exit");
            int input = action.nextInt();
            if (input == 1) {}
            else if (input == 2) {}
            else if (input == 3) {}
            else if (input == 4) {}
            else if (input == 5) {}
            else if (input == 6) {}
            else if (input == 7) {}
            else if (input == 8) {}
            else if (input == 9) {}
            else if (input == 10) {}
            else {
                System.out.println("We do only do numbers from 1-10)");
                System.out.println("Because I am lazy, I will direct you back to the menu, please rename your pet.");
                main(args);
            }
        }
    }
}

>>>>>>> 6497dde9b70252a091f715d3ee94d704ecb3a7d3
