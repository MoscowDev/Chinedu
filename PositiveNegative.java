/*
    prompt a user to "Enter a number: "
    store a number in a variable

    Use a condition statement to check 
    IF number is divisible by 2
    DISPLAY "Positive Even" if true
    check if number is not divisible by 2
    DISPLAY "Positive Odd" if true
    check if number is greater than 0 AND divisible by 2
    DISPLAY "Negative Even" if true
    check if number is less than 0 AND not divisible by 2
    DISPLAY "Negative Odd" if true
    check if its false and
    DISPLAY "Zero" */

import java.util.Scanner;

public class PositiveNegative{
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter a number: ");
int number = scanner.nextInt();

if( number%  2 == 0){
System.out.print("Positive Even");
}
else if(number % 2 != 0){
System.out.print("Positive Odd");
}
else if(number > 0 && number % 2 == 0){
System.out.print("Negative Even");
}
else if(number < 0 && number % 2 != 0){
System.out.print(" Negative Odd");
}
else{
System.out.print("Zero");
}

}
}
