/*


    prompt a user to "Enter temperature: "
    store in a variable

    Use a conditional statement to check 
    IF user entry is less than zero,
    DISPLAY "freezing" if true
    Check IF entry number is greater than or equal zero or less than or equal to 15
    DISPLAY "cold" if true,
    Check IF entry number is greater than or equal 16 or less than or equal to 25
    DISPLAY "warm" if true,
    Check IF entry number is greater than 25
    DISPLAY "Hot" if true,

*/


import java.util.Scanner;

public class Temperature{
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter temperature in Celcius: ");
int temperature = scanner.nextInt();


if(temperature < 0){
System.out.print("FREEZING");
}
else if(temperature >= 0 && temperature <=15 ){
System.out.print("COLD");
}
else if(temperature >= 16 && temperature <=25 ){
System.out.print("WARM");
}
else if(temperature >25){
System.out.print("HOT");
}



}
}