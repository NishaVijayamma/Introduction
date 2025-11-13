package exercise3;
// Create a class WeatherReport
public class WeatherReport {
    // Attributes for temperature and weather description
    private  int temperature;
    private String description;
    // Constructor for temperature and weather description
    public WeatherReport(int temperature,String description){
        this.temperature = temperature;
        this.description= description;
    }
    public String getDescription()
    {
        return "The temparature is "+ temperature+"°C and it is mostly a "+ description+ " day.";

    }
}
