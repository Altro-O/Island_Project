package island.entities.animals.herbivore;

import island.entities.Herbivore;
import island.Settings;

public class Buffalo extends Herbivore {
    public Buffalo() {
        super(Settings.BUFFALO_WEIGHT, Settings.BUFFALO_MAX_SATIETY, Settings.BUFFALO_MAX_SPEED);
    }

    @Override
    public int getMaxCount() {
        return Settings.BUFFALO_MAX_COUNT;
    }
}