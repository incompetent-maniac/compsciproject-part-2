class Play {
    public int playing(int energy) {
        int hurtModifier = (int)(Math.random() * (20 - 1 + 1) + 1);
        if (hurtModifier == 1) {
            Main.health -= 10;
            System.out.println("You tripped and got hurt! And so did your pet!");
        }
        energy += 10;
        if (energy > 100) {
            energy = 100;
        }
        return energy;
    }
}
