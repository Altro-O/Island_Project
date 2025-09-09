package island.entities.animals.predator;

import island.entities.Predator;
import island.Settings;

import java.util.Map;

public class Fox extends Predator {
    public Fox() {
        super(Settings.FOX_WEIGHT, Settings.FOX_MAX_SATIETY, Settings.FOX_MAX_SPEED, Settings.FOX_DIET);
    }

    @Override
    public int getMaxCount() {
        return Settings.FOX_MAX_COUNT;
    }
}