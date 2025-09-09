package island.entities.animals.predator;

import island.entities.Predator;
import island.Settings;

import java.util.Map;

public class Eagle extends Predator {
    public Eagle() {
        super(Settings.EAGLE_WEIGHT, Settings.EAGLE_MAX_SATIETY, Settings.EAGLE_MAX_SPEED, Settings.EAGLE_DIET);
    }

    @Override
    public int getMaxCount() {
        return Settings.EAGLE_MAX_COUNT;
    }
}