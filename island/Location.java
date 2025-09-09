package island;

import island.entities.Animal;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Location {
    private final int x;
    private final int y;
    private final Island island;
    private final List<Animal> animals;
    private double plants;

    public Location(int x, int y, Island island) {
        this.x = x;
        this.y = y;
        this.island = island;
        this.animals = new CopyOnWriteArrayList<>();
        this.plants = Settings.INITIAL_PLANTS_PER_LOCATION;
    }

    public synchronized boolean addAnimal(Animal animal) {
        animals.add(animal);
        animal.setLocation(this);
        return false;
    }
    public synchronized boolean canAddAnimal() {
        return animals.size() < Settings.MAX_ANIMALS_PER_LOCATION;
    }

    public synchronized void removeAnimal(Animal animal) {
        animals.remove(animal);
    }

    public synchronized List<Animal> getAnimals() {
        return new ArrayList<>(animals);
    }

    public synchronized int getAnimalCount(Class<?> animalClass) {
        int count = 0;
        for (Animal animal : animals) {
            if (animal.getClass() == animalClass && animal.isAlive()) {
                count++;
            }
        }
        return count;
    }

    public synchronized double getPlants() {
        return plants;
    }

    public synchronized void addPlants(double amount) {
        plants = Math.min(plants + amount, Settings.MAX_PLANTS_PER_LOCATION);
    }

    public synchronized void removePlants(double amount) {
        plants = Math.max(0, plants - amount);
    }

    public synchronized void growPlants() {
        addPlants(Settings.PLANT_GROWTH_PER_TURN);
    }

    public synchronized void removeDeadAnimals() {
        animals.removeIf(animal -> !animal.isAlive());
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Island getIsland() {
        return island;
    }
}