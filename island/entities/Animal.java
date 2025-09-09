package island.entities;

import island.Location;
import island.Settings;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public abstract class Animal {
    protected double weight;
    protected double maxSatiety;
    protected double satiety;
    protected int maxSpeed;
    protected boolean isAlive = true;
    protected Location location;
    protected final Random random = new Random();

    public Animal(double weight, double maxSatiety, int maxSpeed) {
        this.weight = weight;
        this.maxSatiety = maxSatiety;
        this.satiety = maxSatiety / 2;
        this.maxSpeed = maxSpeed;
    }

    public abstract void eat();

    public void move() {
        if (!isAlive || maxSpeed == 0) return;

        int steps = random.nextInt(maxSpeed) + 1;
        int direction = random.nextInt(4); // 0: up, 1: right, 2: down, 3: left

        int newX = location.getX();
        int newY = location.getY();

        for (int i = 0; i < steps; i++) {
            switch (direction) {
                case 0: if (newY > 0) newY--; break;
                case 1: if (newX < Settings.ISLAND_WIDTH - 1) newX++; break;
                case 2: if (newY < Settings.ISLAND_HEIGHT - 1) newY++; break;
                case 3: if (newX > 0) newX--; break;
            }
        }

        // Move to new location if it's different
        if (newX != location.getX() || newY != location.getY()) {
            Location newLocation = location.getIsland().getLocation(newX, newY);
            if (newLocation != null) {
                location.removeAnimal(this);
                newLocation.addAnimal(this);
                this.location = newLocation;
            }
        }
    }

    public void multiply() {
        if (!isAlive || satiety < maxSatiety * 0.5) return;
        if (location.getAnimals().size() >= Settings.MAX_ANIMALS_PER_LOCATION) return;
        boolean hasPartner = false;
        for (Animal animal : location.getAnimals()) {
            if (animal != this && animal.getClass() == this.getClass() && animal.isAlive) {
                hasPartner = true;
                break;
            }
        }

        if (hasPartner && location.getAnimalCount(this.getClass()) < getMaxCount()) {
            try {
                Animal baby = this.getClass().getDeclaredConstructor().newInstance();
                if (location.addAnimal(baby)) { // Используем измененный метод addAnimal
                    baby.setLocation(location);
                    satiety *= Settings.REPRODUCTION_ENERGY_COST; // Используем настройку
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void starve() {
        satiety -= maxSatiety * Settings.STARVATION_RATE;
        if (satiety <= 0) {
            die();
        }
    }

    public void die() {
        isAlive = false;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public double getWeight() {
        return weight;
    }

    public double getSatiety() {
        return satiety;
    }

    public void setSatiety(double satiety) {
        this.satiety = Math.min(satiety, maxSatiety);
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public abstract int getMaxCount();

    protected boolean tryToEat(Animal prey, int probability) {
        if (ThreadLocalRandom.current().nextInt(100) < probability) {
            double foodAmount = Math.min(prey.getWeight(), maxSatiety - satiety);
            setSatiety(satiety + foodAmount);
            prey.die();
            return true;
        }
        return false;
    }
}