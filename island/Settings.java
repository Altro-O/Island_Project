package island;

import island.entities.animals.herbivore.*;
import island.entities.animals.predator.*;

import java.util.Map;
import java.util.HashMap;

public class Settings {
    // Настройки острова
    public static final int ISLAND_WIDTH = 20;
    public static final int ISLAND_HEIGHT = 10;
    public static final int PLANT_GROWTH_PER_TURN = 10;
    public static final int SIMULATION_TICK_DELAY_MS = 1000;
    public static final int INITIAL_PLANTS_PER_LOCATION = 100;
    public static final int MAX_PLANTS_PER_LOCATION = 200;

    // Животные настройки
    public static final double WOLF_WEIGHT = 50;
    public static final int WOLF_MAX_COUNT = 30;
    public static final int WOLF_MAX_SPEED = 3;
    public static final double WOLF_MAX_SATIETY = 8;
    public static final Map<String, Integer> WOLF_DIET = new HashMap<>();

    public static final double BOA_WEIGHT = 15;
    public static final int BOA_MAX_COUNT = 30;
    public static final int BOA_MAX_SPEED = 1;
    public static final double BOA_MAX_SATIETY = 3;
    public static final Map<String, Integer> BOA_DIET = new HashMap<>();

    public static final double FOX_WEIGHT = 8;
    public static final int FOX_MAX_COUNT = 30;
    public static final int FOX_MAX_SPEED = 2;
    public static final double FOX_MAX_SATIETY = 2;
    public static final Map<String, Integer> FOX_DIET = new HashMap<>();

    public static final double BEAR_WEIGHT = 500;
    public static final int BEAR_MAX_COUNT = 5;
    public static final int BEAR_MAX_SPEED = 2;
    public static final double BEAR_MAX_SATIETY = 80;
    public static final Map<String, Integer> BEAR_DIET = new HashMap<>();

    public static final double EAGLE_WEIGHT = 6;
    public static final int EAGLE_MAX_COUNT = 20;
    public static final int EAGLE_MAX_SPEED = 3;
    public static final double EAGLE_MAX_SATIETY = 1;
    public static final Map<String, Integer> EAGLE_DIET = new HashMap<>();

    public static final double HORSE_WEIGHT = 400;
    public static final int HORSE_MAX_COUNT = 20;
    public static final int HORSE_MAX_SPEED = 4;
    public static final double HORSE_MAX_SATIETY = 60;

    public static final double DEER_WEIGHT = 300;
    public static final int DEER_MAX_COUNT = 20;
    public static final int DEER_MAX_SPEED = 4;
    public static final double DEER_MAX_SATIETY = 50;

    public static final double RABBIT_WEIGHT = 2;
    public static final int RABBIT_MAX_COUNT = 150;
    public static final int RABBIT_MAX_SPEED = 2;
    public static final double RABBIT_MAX_SATIETY = 0.45;

    public static final double MOUSE_WEIGHT = 0.05;
    public static final int MOUSE_MAX_COUNT = 500;
    public static final int MOUSE_MAX_SPEED = 1;
    public static final double MOUSE_MAX_SATIETY = 0.01;

    public static final double GOAT_WEIGHT = 60;
    public static final int GOAT_MAX_COUNT = 140;
    public static final int GOAT_MAX_SPEED = 3;
    public static final double GOAT_MAX_SATIETY = 10;

    public static final double SHEEP_WEIGHT = 70;
    public static final int SHEEP_MAX_COUNT = 140;
    public static final int SHEEP_MAX_SPEED = 3;
    public static final double SHEEP_MAX_SATIETY = 15;

    public static final double BOAR_WEIGHT = 400;
    public static final int BOAR_MAX_COUNT = 50;
    public static final int BOAR_MAX_SPEED = 2;
    public static final double BOAR_MAX_SATIETY = 50;

    public static final double BUFFALO_WEIGHT = 700;
    public static final int BUFFALO_MAX_COUNT = 10;
    public static final int BUFFALO_MAX_SPEED = 3;
    public static final double BUFFALO_MAX_SATIETY = 100;

    public static final double DUCK_WEIGHT = 1;
    public static final int DUCK_MAX_COUNT = 200;
    public static final int DUCK_MAX_SPEED = 4;
    public static final double DUCK_MAX_SATIETY = 0.15;

    public static final double CATERPILLAR_WEIGHT = 0.01;
    public static final int CATERPILLAR_MAX_COUNT = 1000;
    public static final int CATERPILLAR_MAX_SPEED = 0;
    public static final double CATERPILLAR_MAX_SATIETY = 0;

    // Баланс,попытки его создать
    public static final double STARVATION_RATE = 0.05;
    public static final double REPRODUCTION_ENERGY_COST = 0.5;
    public static final int MAX_ANIMALS_PER_LOCATION = 100;

    public static final Map<Class, String> ANIMAL_SYMBOLS = new HashMap<>();

    static {
        ANIMAL_SYMBOLS.put(Wolf.class, "🐺");
        ANIMAL_SYMBOLS.put(Boa.class, "🐍");
        ANIMAL_SYMBOLS.put(Fox.class, "🦊");
        ANIMAL_SYMBOLS.put(Bear.class, "🐻");
        ANIMAL_SYMBOLS.put(Eagle.class, "🦅");
        ANIMAL_SYMBOLS.put(Horse.class, "🐎");
        ANIMAL_SYMBOLS.put(Deer.class, "🦌");
        ANIMAL_SYMBOLS.put(Rabbit.class, "🐇");
        ANIMAL_SYMBOLS.put(Mouse.class, "🐁");
        ANIMAL_SYMBOLS.put(Goat.class, "🐐");
        ANIMAL_SYMBOLS.put(Sheep.class, "🐑");
        ANIMAL_SYMBOLS.put(Boar.class, "🐗");
        ANIMAL_SYMBOLS.put(Buffalo.class, "🐃");
        ANIMAL_SYMBOLS.put(Duck.class, "🦆");
        ANIMAL_SYMBOLS.put(Caterpillar.class, "🐛");
    }

    static {
        // Wolf diet
        WOLF_DIET.put("Horse", 10);
        WOLF_DIET.put("Deer", 15);
        WOLF_DIET.put("Rabbit", 60);
        WOLF_DIET.put("Mouse", 80);
        WOLF_DIET.put("Goat", 60);
        WOLF_DIET.put("Sheep", 70);
        WOLF_DIET.put("Boar", 15);
        WOLF_DIET.put("Buffalo", 10);
        WOLF_DIET.put("Duck", 40);

        // Boa diet
        BOA_DIET.put("Fox", 15);
        BOA_DIET.put("Rabbit", 20);
        BOA_DIET.put("Mouse", 40);
        BOA_DIET.put("Duck", 10);

        // Fox diet
        FOX_DIET.put("Rabbit", 70);
        FOX_DIET.put("Mouse", 90);
        FOX_DIET.put("Duck", 60);
        FOX_DIET.put("Caterpillar", 40);

        // Bear diet
        BEAR_DIET.put("Boa", 80);
        BEAR_DIET.put("Horse", 40);
        BEAR_DIET.put("Deer", 80);
        BEAR_DIET.put("Rabbit", 80);
        BEAR_DIET.put("Mouse", 90);
        BEAR_DIET.put("Goat", 70);
        BEAR_DIET.put("Sheep", 70);
        BEAR_DIET.put("Boar", 50);
        BEAR_DIET.put("Buffalo", 20);
        BEAR_DIET.put("Duck", 10);

        // Eagle diet
        EAGLE_DIET.put("Fox", 10);
        EAGLE_DIET.put("Rabbit", 90);
        EAGLE_DIET.put("Mouse", 90);
        EAGLE_DIET.put("Duck", 80);
    }
}