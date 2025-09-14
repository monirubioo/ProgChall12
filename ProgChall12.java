import java.util.Scanner;
/**
 * This program obtains a city name from the user, transforms it into a String
 * and then it returns the number of characters in it, the name in lower and
 * upper cases and its first character. 
 * @author Monica Rubio
 * @version v1.1
 * @since September 11, 2025
 */

public class ProgChall12
{
    public static void main (String []args){
       //Strings defined part I
       String cityName;     //User's written city 
       int stringSize;
       
       //Create a Scanner object to obtain input from the user
       Scanner input = new Scanner (System.in);
        
       //Get the user to type a city
       System.out.print("Enter a city:");
       cityName = input.nextLine();
       
       //Strings defined part II
       stringSize = cityName.length();
       String bigCityName = cityName.toUpperCase();
       String smallCityName = cityName.toLowerCase();
       char letter = cityName.charAt(0);
       
       //Stating the number of characters in city given by user
       System.out.println("The city entered has: " + stringSize 
                           + " characters");
                           
       //Prints city name in upper case letters                    
       System.out.println("In upper case: " + bigCityName); 
       
       //Prints city name in lower case letters
       System.out.println("In lower case: " + smallCityName);
       
       //Prints first character in city name
       System.out.println("First character: " + letter);
    }
}