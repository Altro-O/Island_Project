package island;

import island.entities.Animal;
import island.entities.animals.herbivore.*;
import island.entities.animals.predator.*;

import java.util.HashMap;
import java.util.Map;

public class Statistics {
    private final Island island;
    private int turn = 0;

    public Statistics(Island island) {
        this.island = island;
    }

    public void collectAndPrintStatistics() {
        turn++;
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🌴 Цикл" + turn + " | ОСТРОВ " + island.getWidth() + "x" + island.getHeight() + " 🌴");
        System.out.println("=".repeat(50));

        Map<Class, Integer> animalCounts = new HashMap<>();
        double totalPlants = 0;

        for (Location location : island.getAllLocations()) {
            totalPlants += location.getPlants();

            for (Animal animal : location.getAnimals()) {
                if (animal.isAlive()) {
                    Class animalClass = animal.getClass();
                    animalCounts.put(animalClass, animalCounts.getOrDefault(animalClass, 0) + 1);
                }
            }
        }

        // Хищники с иконками
        System.out.println("\n🦁 ХИЩНИКИ:");
        printAnimalCount(Wolf.class, animalCounts);
        printAnimalCount(Boa.class, animalCounts);
        printAnimalCount(Fox.class, animalCounts);
        printAnimalCount(Bear.class, animalCounts);
        printAnimalCount(Eagle.class, animalCounts);

        // Травоядные с иконками
        System.out.println("\n🌿 ТРАВОЯДНЫЕ:");
        printAnimalCount(Horse.class, animalCounts);
        printAnimalCount(Deer.class, animalCounts);
        printAnimalCount(Rabbit.class, animalCounts);
        printAnimalCount(Mouse.class, animalCounts);
        printAnimalCount(Goat.class, animalCounts);
        printAnimalCount(Sheep.class, animalCounts);
        printAnimalCount(Boar.class, animalCounts);
        printAnimalCount(Buffalo.class, animalCounts);
        printAnimalCount(Duck.class, animalCounts);
        printAnimalCount(Caterpillar.class, animalCounts);

        // Растения
        int plantPercentage = (int) ((totalPlants / (island.getWidth() * island.getHeight() * Settings.MAX_PLANTS_PER_LOCATION)) * 100);
        System.out.println("\n🌳 РАСТЕНИЯ: " + (int) totalPlants + " (" + plantPercentage + "% от макс.)");

        // Общая статистика
        int totalAnimals = animalCounts.values().stream().mapToInt(Integer::intValue).sum();
        System.out.println("📊 ВСЕГО ЖИВОТНЫХ: " + totalAnimals);
        System.out.println("=".repeat(50));
    }

    private void printAnimalCount(Class animalClass, Map<Class, Integer> animalCounts) {
        int count = animalCounts.getOrDefault(animalClass, 0);
        String symbol = Settings.ANIMAL_SYMBOLS.get(animalClass);
        String name = getRussianName(animalClass);
        int maxPerCell = getMaxCount(animalClass);
        int maxTotal = maxPerCell * island.getWidth() * island.getHeight();
        int percentage = maxTotal > 0 ? (count * 100) / maxTotal : 0;

        System.out.printf("%s %s: %d/%d (заполнение острова: %d%%)%n",
                symbol, name, count, maxTotal, percentage);
    }

    private String getRussianName(Class animalClass) {
        Map<Class, String> names = new HashMap<>();
        names.put(Wolf.class, "Волки");
        names.put(Boa.class, "Удавы");
        names.put(Fox.class, "Лисы");
        names.put(Bear.class, "Медведи");
        names.put(Eagle.class, "Орлы");
        names.put(Horse.class, "Лошади");
        names.put(Deer.class, "Олени");
        names.put(Rabbit.class, "Кролики");
        names.put(Mouse.class, "Мыши");
        names.put(Goat.class, "Козы");
        names.put(Sheep.class, "Овцы");
        names.put(Boar.class, "Кабаны");
        names.put(Buffalo.class, "Буйволы");
        names.put(Duck.class, "Утки");
        names.put(Caterpillar.class, "Гусеницы");

        return names.getOrDefault(animalClass, animalClass.getSimpleName());
    }

    private int getMaxCount(Class animalClass) {
        Map<Class, Integer> maxCounts = new HashMap<>();
        maxCounts.put(Wolf.class, Settings.WOLF_MAX_COUNT);
        maxCounts.put(Boa.class, Settings.BOA_MAX_COUNT);
        maxCounts.put(Fox.class, Settings.FOX_MAX_COUNT);
        maxCounts.put(Bear.class, Settings.BEAR_MAX_COUNT);
        maxCounts.put(Eagle.class, Settings.EAGLE_MAX_COUNT);
        maxCounts.put(Horse.class, Settings.HORSE_MAX_COUNT);
        maxCounts.put(Deer.class, Settings.DEER_MAX_COUNT);
        maxCounts.put(Rabbit.class, Settings.RABBIT_MAX_COUNT);
        maxCounts.put(Mouse.class, Settings.MOUSE_MAX_COUNT);
        maxCounts.put(Goat.class, Settings.GOAT_MAX_COUNT);
        maxCounts.put(Sheep.class, Settings.SHEEP_MAX_COUNT);
        maxCounts.put(Boar.class, Settings.BOAR_MAX_COUNT);
        maxCounts.put(Buffalo.class, Settings.BUFFALO_MAX_COUNT);
        maxCounts.put(Duck.class, Settings.DUCK_MAX_COUNT);
        maxCounts.put(Caterpillar.class, Settings.CATERPILLAR_MAX_COUNT);

        return maxCounts.getOrDefault(animalClass, 0);
    }
}