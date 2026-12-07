public class Play {
    public static int playing(int patience, int health) {
        int hurtModifier = (int)(Math.random() * (20 - 1 + 1) + 1);
        if (hurtModifier == 1) {
            health -= 10;
            System.out.println("You triped and got hurt! And so did your pet!");
            return health;
        }
        patience += 10;
        return patience;
    }
}
