public class food {
    public int feed(int hunger, int amount, int stockpileFood) {
        stockpileFood -= amount;
        hunger += amount;
        if (hunger > 100) {
            hunger = 100;
        }
        return hunger;
    }
}
        
    

