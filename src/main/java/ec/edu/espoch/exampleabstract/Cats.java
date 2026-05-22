package ec.edu.espoch.exampleabstract;

public abstract class Cats extends Felines{

    @Override
    public String getScientificName() {
        return "Felis silvestris catus";
    }

    @Override
    public String getSound() {
        return "meowing";
    }

    @Override
    public String getFood() {
        return "mice";
    }

    @Override
    public String getHabiat() {
        return "domestic";
    }
}
