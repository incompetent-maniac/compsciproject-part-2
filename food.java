public class Food {
    public int feed(int hunger, int amount) {
        Main.stockpileFood -= amount;
        hunger += (amount * 10);
        if (hunger > 100) {
            hunger = 100;
        }
        return hunger;
    }
}
        
    

