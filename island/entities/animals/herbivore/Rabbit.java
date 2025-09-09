package island.entities.animals.herbivore;

import island.entities.Herbivore;
import island.Settings;

public class Rabbit extends Herbivore {
    public Rabbit() {
        super(Settings.RABBIT_WEIGHT, Settings.RABBIT_MAX_SATIETY, Settings.RABBIT_MAX_SPEED);
    }

    @Override
    public int getMaxCount() {
        return Settings.RABBIT_MAX_COUNT;
    }
}