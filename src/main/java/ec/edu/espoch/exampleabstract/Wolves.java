package ec.edu.espoch.exampleabstract;

public abstract class Wolves extends Canids{
        @Override
    public String getScientificName(){
           return "Canis lupus"; 
    }

    
    @Override
    public String getSound(){
        return "howling";
}

    @Override
    public String getFood(){
            return "carnivorous";
    }

    @Override
    public String getHabiat(){
          return "forest";         
          }
     }