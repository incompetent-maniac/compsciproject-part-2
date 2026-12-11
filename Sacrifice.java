class Sacrifice {
    public void performSacrifice(String nameInput) {
        System.out.println("You have sacrificed " + nameInput + ".");
        Main.health -= 100;
        Main.money += 1000000;
    }
}
