package island.multithreading;

import island.Island;
import island.Location;
import island.Settings;
import island.entities.Animal;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Simulation {
    private final Island island;
    private final ScheduledExecutorService mainExecutor;
    private final ExecutorService animalExecutor; // Новый пул для обработки животных

    public Simulation(Island island) {
        this.island = island;
        this.mainExecutor = Executors.newScheduledThreadPool(3);

        // Используем все доступные процессоры для обработки животных
        this.animalExecutor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
    }

    public void start() {
        mainExecutor.scheduleAtFixedRate(() -> {
            island.growPlants();
        }, 0, Settings.SIMULATION_TICK_DELAY_MS, TimeUnit.MILLISECONDS);

        mainExecutor.scheduleAtFixedRate(() -> {
            processAnimalsInParallel();
        }, 0, Settings.SIMULATION_TICK_DELAY_MS, TimeUnit.MILLISECONDS);

        // Schedule statistics collection
        mainExecutor.scheduleAtFixedRate(() -> {
            island.getStatistics().collectAndPrintStatistics();
            island.removeDeadAnimals();
        }, 0, Settings.SIMULATION_TICK_DELAY_MS, TimeUnit.MILLISECONDS);
    }

    public void stop() {
        mainExecutor.shutdown();
        animalExecutor.shutdown();

        try {
            if (!mainExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                mainExecutor.shutdownNow();
            }
            if (!animalExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                animalExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            mainExecutor.shutdownNow();
            animalExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    private void processAnimalsInParallel() {
        List<Location> allLocations = island.getAllLocations();
        List<Future<?>> futures = new ArrayList<>();

        for (Location location : allLocations) {
            futures.add(animalExecutor.submit(() -> processLocationAnimals(location)));
        }

        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error processing animals: " + e.getMessage());
            }
        }
    }

    private void processLocationAnimals(Location location) {
        List<Animal> animals = location.getAnimals();

        for (Animal animal : animals) {
            if (animal.isAlive()) {
                try {
                    animal.eat();
                    animal.move();
                    animal.multiply();
                    animal.starve();
                } catch (Exception e) {
                    System.err.println("Error processing animal: " + e.getMessage());
                }
            }
        }
    }
}