package island.entities.animals.herbivore;

import island.entities.Herbivore;
import island.Settings;

public class Goat extends Herbivore {
    public Goat() {
        super(Settings.GOAT_WEIGHT, Settings.GOAT_MAX_SATIETY, Settings.GOAT_MAX_SPEED);
    }

    @Override
    public int getMaxCount() {
        return Settings.GOAT_MAX_COUNT;
    }
}