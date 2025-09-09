package island.entities.animals.predator;

import island.entities.Predator;
import island.Settings;

import java.util.Map;

public class Bear extends Predator {
    public Bear() {
        super(Settings.BEAR_WEIGHT, Settings.BEAR_MAX_SATIETY, Settings.BEAR_MAX_SPEED, Settings.BEAR_DIET);
    }

    @Override
    public int getMaxCount() {
        return Settings.BEAR_MAX_COUNT;
    }
}