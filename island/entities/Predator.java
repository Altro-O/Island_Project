package island.entities;

import java.util.Map;

public abstract class Predator extends Animal {
    protected Map<String, Integer> diet;

    public Predator(double weight, double maxSatiety, int maxSpeed, Map<String, Integer> diet) {
        super(weight, maxSatiety, maxSpeed);
        this.diet = diet;
    }

    @Override
    public void eat() {
        if (!isAlive) return;

        // Зищные едят остальных животных
        for (Animal animal : location.getAnimals()) {
            if (animal != this && animal.isAlive && diet.containsKey(animal.getClass().getSimpleName())) {
                int probability = diet.get(animal.getClass().getSimpleName());
                if (tryToEat(animal, probability)) {
                    return; // Остановка, когда наелись
                }
            }
        }
    }
}