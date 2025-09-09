package island.entities.animals.herbivore;

import island.entities.Herbivore;
import island.Settings;

public class Caterpillar extends Herbivore {
    public Caterpillar() {
        super(Settings.CATERPILLAR_WEIGHT, Settings.CATERPILLAR_MAX_SATIETY, Settings.CATERPILLAR_MAX_SPEED);
    }

    @Override
    public int getMaxCount() {
        return Settings.CATERPILLAR_MAX_COUNT;
    }
}