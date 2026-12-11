class Robbery {
    public void commitRobbery(String nameInput) {
        Main.energy -= 10;
        int risk = (int)(Math.random() * (20 - 1 + 1) + 1);
        if (risk == 1) {
            Main.money -= 25;
            System.out.println("The feds got you! Time to pay fines! (Fine is $25 dollars)");
            return;
        }
        if (risk <= 5 && risk >= 2) {
            Main.money += 10;
            System.out.println("You stole a random stranger's wallet! They had 10 bucks.");
            return;
        }
        if (risk <= 14 && risk >= 6) {
            Main.money += 25;
            System.out.println(nameInput + " threatened a cashier! The mininum wage employee gave you 25 bucks!");
            return;
        }
        if (risk <= 19 && risk >= 15) {
            Main.money += 40;
            System.out.println(nameInput + " broke into a random stranger's house and stole 40 bucks in goods!");
            return;
        }
        if (risk == 20) {
            Main.money += 500;
            System.out.println(nameInput + " robbed a bank and stole 500 bucks!");
            return;
        }
    }
}
