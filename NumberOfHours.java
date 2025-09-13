/*
    prompt a user to "Enter number of hours: "
    store a number in a variable

    prompt a user to "Enter hourly rate: "
    store a number in a variable

    CALCULATE percentage of the hourly rate by dividing  it by 100
    sum up the rate with the  number of our entry and store in a variable.
    multiply the value of the variable 1.5 to get the hourly rate and store in a   variabe eg, pay.

    use conditional statement to check IF hourlyrate is greater than 40 THEN
    DISPLAY "Hourly rate  " to be equal to variable called pay.

    
  */
   



import java.util.Scanner;

public class NumberOfHours{
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter number of hours: ");
double number = scanner.nextDouble();

System.out.print("Enter hourly rate: ");
double rate = scanner.nextDouble();

double  percentage = rate/100;

double summer= percentage*number;

double pay = summer   * (1.5);

if(number > 40){
System.out.print( "Hourly rate is " +pay);
}
}

}