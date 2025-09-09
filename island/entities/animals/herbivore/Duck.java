package island.entities.animals.herbivore;

import island.entities.Herbivore;
import island.Settings;

public class Duck extends Herbivore {
    public Duck() {
        super(Settings.DUCK_WEIGHT, Settings.DUCK_MAX_SATIETY, Settings.DUCK_MAX_SPEED);
    }

    @Override
    public int getMaxCount() {
        return Settings.DUCK_MAX_COUNT;
    }
}