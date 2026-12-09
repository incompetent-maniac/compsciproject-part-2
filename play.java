public class Play {
    public int playing(int patience) {
        int hurtModifier = (int)(Math.random() * (20 - 1 + 1) + 1);
        if (hurtModifier == 1) {
            Main.health -= 10;
            System.out.println("You triped and got hurt! And so did your pet!");
        }
        patience += 10;
        return patience;
    }
}
