package island.entities.animals.herbivore;

import island.entities.Herbivore;
import island.Settings;

public class Horse extends Herbivore {
    public Horse() {
        super(Settings.HORSE_WEIGHT, Settings.HORSE_MAX_SATIETY, Settings.HORSE_MAX_SPEED);
    }

    @Override
    public int getMaxCount() {
        return Settings.HORSE_MAX_COUNT;
    }
}