import java.util.Scanner; 
public class WeatherAlert { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        // Input values 
        System.out.print("Enter Temperature (°C): "); 
        double temp = sc.nextDouble(); 
        System.out.print("Enter Humidity (%): "); 
        double humidity = sc.nextDouble(); 
        System.out.print("Enter Wind Speed (km/h): "); 
        double wind = sc.nextDouble(); 
 
        // Determine alert level 
        if (temp > 40 || humidity > 85 || wind > 70) { 
            System.out.println("Weather Alert Level: EXTREME"); 
        }  
        else if (temp > 35 || humidity > 70 || wind > 40) { 
            System.out.println("Weather Alert Level: HIGH"); 
        }  
        else if (temp > 30 || humidity > 55 || wind > 20) { 
            System.out.println("Weather Alert Level: MODERATE"); 
        }  
        else { 
            System.out.println("Weather Alert Level: LOW"); 
        } 
    }    }