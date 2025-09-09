package island.entities.animals.herbivore;

import island.entities.Herbivore;
import island.Settings;

public class Mouse extends Herbivore {
    public Mouse() {
        super(Settings.MOUSE_WEIGHT, Settings.MOUSE_MAX_SATIETY, Settings.MOUSE_MAX_SPEED);
    }

    @Override
    public int getMaxCount() {
        return Settings.MOUSE_MAX_COUNT;
    }
}