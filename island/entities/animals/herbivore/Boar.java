package island.entities.animals.herbivore;

import island.entities.Herbivore;
import island.Settings;

public class Boar extends Herbivore {
    public Boar() {
        super(Settings.BOAR_WEIGHT, Settings.BOAR_MAX_SATIETY, Settings.BOAR_MAX_SPEED);
    }

    @Override
    public int getMaxCount() {
        return Settings.BOAR_MAX_COUNT;
    }
}