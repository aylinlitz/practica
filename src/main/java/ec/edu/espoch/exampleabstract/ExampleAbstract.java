package ec.edu.espoch.exampleabstract;

public class ExampleAbstract {

    public static void main(String[] args) {
        
        //create objects
        Animal animal=new Dogs();
        Animal animalOne=new Cats();
        Animal animalTwo=new Lions();
        Animal animalThree=new Wolves();
        Animal animalFour=new Dogs();
        
        //create arrays
        Animal[] animals= new Animal[4];
        animals[0]=animalOne;
        animals[1]=animalTwo;
        animals[2]=animalThree;
        animals[3]=animalFour;
        
        for (int i=0; i < animals.length; i++){
        System.out.println("Name Scientific:" + animals[i].getScientificName();
    }
               
        
    }
}
