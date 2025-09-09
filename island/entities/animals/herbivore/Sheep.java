package island.entities.animals.herbivore;

import island.entities.Herbivore;
import island.Settings;

public class Sheep extends Herbivore {
    public Sheep() {
        super(Settings.SHEEP_WEIGHT, Settings.SHEEP_MAX_SATIETY, Settings.SHEEP_MAX_SPEED);
    }

    @Override
    public int getMaxCount() {
        return Settings.SHEEP_MAX_COUNT;
    }
}