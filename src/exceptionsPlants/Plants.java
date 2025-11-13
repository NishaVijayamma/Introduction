package exceptionsPlants;

public class Plants {
    // Attributes
    private  String plantName;
    private double height;
    private String plantPlace;
    // constructor
    public Plants(String name,double height,String place){
        this.plantName =name;
        this.height = height;
        this.plantPlace = place;
    }
    // method to return plant properties
    public String getPlantProperties(){
        return "["+plantName+ " , " + height + " , "+ plantPlace+ "]";
    }

}
