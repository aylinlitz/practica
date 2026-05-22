package ec.edu.espoch.exampleabstract;

public abstract class Lions extends Felines{

    @Override
    public String getScientificName() {
        return "Panthera leo";
    }

    @Override
    public String getSound() {
        return "roaring";
    }

    @Override
    public String getFood() {
        return "carnivorous";
    }

    @Override
    public String getHabiat() {
        return "grassland";
    }
}
