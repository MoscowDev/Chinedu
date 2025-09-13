/*
  prompt a user to "Enter three different numbers: "
    store in three different variables

    Use a conditional statement to check 
    user entries for the largest number input ,
    DISPLAY "largest" if conditions are true
   
*/

import java.util.Scanner;

public class Largest{
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter first number ");
int first = scanner.nextInt();

System.out.print("Enter second number ");
int second = scanner.nextInt();

System.out.print("Enter third number ");
int third = scanner.nextInt();

int largest = first;

if(second > largest){
largest = second;
}
if(third > largest){
largest = third;
}
System.out.print("Largest number: " + largest);
}
}