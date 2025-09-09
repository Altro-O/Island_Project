package island.entities.animals.herbivore;

import island.entities.Herbivore;
import island.Settings;

public class Deer extends Herbivore {
    public Deer() {
        super(Settings.DEER_WEIGHT, Settings.DEER_MAX_SATIETY, Settings.DEER_MAX_SPEED);
    }

    @Override
    public int getMaxCount() {
        return Settings.DEER_MAX_COUNT;
    }
}