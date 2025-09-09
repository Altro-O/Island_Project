package island.entities;

import island.Location;
import island.Settings;

public abstract class Herbivore extends Animal {
    public Herbivore(double weight, double maxSatiety, int maxSpeed) {
        super(weight, maxSatiety, maxSpeed);
    }

    @Override
    public void eat() {
        if (!isAlive) return;

        // Травоядные едят травку
        if (location.getPlants() > 0) {
            double plantsToEat = Math.min(location.getPlants(), maxSatiety - satiety);
            setSatiety(satiety + plantsToEat);
            location.removePlants(plantsToEat);
        }
    }
}