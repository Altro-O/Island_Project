package island.entities.animals.predator;

import island.entities.Predator;
import island.Settings;

import java.util.Map;

public class Boa extends Predator {
    public Boa() {
        super(Settings.BOA_WEIGHT, Settings.BOA_MAX_SATIETY, Settings.BOA_MAX_SPEED, Settings.BOA_DIET);
    }

    @Override
    public int getMaxCount() {
        return Settings.BOA_MAX_COUNT;
    }
}