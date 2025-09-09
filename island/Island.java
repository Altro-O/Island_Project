package island;

import island.entities.Animal;
import island.entities.animals.herbivore.*;
import island.entities.animals.predator.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Island {
    private final int width;
    private final int height;
    private final Location[][] locations;
    private final Statistics statistics;

    public Island(int width, int height) {
        this.width = width;
        this.height = height;
        this.locations = new Location[width][height];
        this.statistics = new Statistics(this);

        initializeLocations();
        populateIsland();
    }

    private void initializeLocations() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                locations[x][y] = new Location(x, y, this);
            }
        }
    }

    private void populateIsland() {
        Random random = new Random();

        // Добавляем хищников
        addAnimals(Wolf.class, 20, random);
        addAnimals(Boa.class, 30, random);
        addAnimals(Fox.class, 30, random);
        addAnimals(Bear.class, 5, random);
        addAnimals(Eagle.class, 20, random);

        // Добавили травоядных
        addAnimals(Horse.class, 20, random);
        addAnimals(Deer.class, 20, random);
        addAnimals(Rabbit.class, 100, random);
        addAnimals(Mouse.class, 200, random);
        addAnimals(Goat.class, 100, random);
        addAnimals(Sheep.class, 100, random);
        addAnimals(Boar.class, 50, random);
        addAnimals(Buffalo.class, 10, random);
        addAnimals(Duck.class, 150, random);
        addAnimals(Caterpillar.class, 500, random);
    }

    private <T extends Animal> void addAnimals(Class<T> animalClass, int count, Random random) {
        try {
            for (int i = 0; i < count; i++) {
                T animal = animalClass.getDeclaredConstructor().newInstance();
                int x = random.nextInt(width);
                int y = random.nextInt(height);
                locations[x][y].addAnimal(animal);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Location getLocation(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            return locations[x][y];
        }
        return null;
    }

    public List<Location> getAllLocations() {
        List<Location> allLocations = new ArrayList<>();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                allLocations.add(locations[x][y]);
            }
        }
        return allLocations;
    }

    public void growPlants() {
        for (Location location : getAllLocations()) {
            location.growPlants();
        }
    }

    public void removeDeadAnimals() {
        for (Location location : getAllLocations()) {
            location.removeDeadAnimals();
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Statistics getStatistics() {
        return statistics;
    }
}