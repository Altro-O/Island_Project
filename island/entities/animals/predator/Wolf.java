package island.entities.animals.predator;

import island.entities.Predator;
import island.Settings;

import java.util.Map;

public class Wolf extends Predator {
    public Wolf() {
        super(Settings.WOLF_WEIGHT, Settings.WOLF_MAX_SATIETY, Settings.WOLF_MAX_SPEED, Settings.WOLF_DIET);
    }

    @Override
    public int getMaxCount() {
        return Settings.WOLF_MAX_COUNT;
    }
}