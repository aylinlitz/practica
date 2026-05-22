package ec.edu.espoch.exampleabstract;

public class Dogs extends Canids {

    @Override
    public String getScientificName(){
           return "Canis lupus familiaris"; 
    }

    
    @Override
    public String getSound(){
        return "barking";
}

    @Override
    public String getFood(){
            return "carnivorous";
    }

    @Override
    public String getHabiat(){
          return "domestic";  
    }

}
