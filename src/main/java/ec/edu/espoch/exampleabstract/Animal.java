package ec.edu.espoch.exampleabstract;

public abstract class Animal {

    private String sounds;
    private String food;
    private String habitat;
    private String scientificName;

    public abstract String getScientificName();

    public abstract String getSound();

    public abstract String getFood();

    public abstract String getHabiat();

}
