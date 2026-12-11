class Sacrifice {
    public void performSacrifice(String nameInput) {
        System.out.println("You have sacrificed " + nameInput + ".");
        Main.health -= 100;
        Main.money += 1000000;
        System.out.println("A wooden man shows up to your door, baseball bat in hand, and hands you a $1,000,000 briefcase and leaves with " + nameInput + "'s corpse.");
    }
}
