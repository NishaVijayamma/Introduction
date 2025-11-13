package exercise3;
// create a main method for class WeatherReport
public class weatherMain {
    public static void main(String[] args) {
        // Create object for class WeatherReport
        WeatherReport myWeatherReport = new WeatherReport(5, "rainy");
        System.out.println(myWeatherReport.getDescription());
    }

}
