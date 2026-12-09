class Sleep {
    public int sleeping(int energy) {
        energy += 20;
        if (energy > 100) {
            energy = 100;
        }
        return energy;
    }
}
