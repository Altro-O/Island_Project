package island;

import island.multithreading.Simulation;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Island Simulation...");

        Island island = new Island(Settings.ISLAND_WIDTH, Settings.ISLAND_HEIGHT);
        Simulation simulation = new Simulation(island);

        simulation.start();

        try {
            Thread.sleep(Settings.SIMULATION_TICK_DELAY_MS * 100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        simulation.stop();
        System.out.println("Simulation completed.");
    }
}