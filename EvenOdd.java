/*


    prompt a user to "Enter number: "
    store  number in a variable

    Use a conditional statement to check 
    IF user entry number is divisible by two
    DISPLAY "Even" if true
    Check IF entry number is divisible by 3
    DISPLAY "Odd" if true
    if the conditons are false,
    DISPLAY "Invalid"

*/


import java.util.Scanner;

public class EvenOdd{
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter a number: ");
int number = scanner.nextInt();

if( number % 2 == 0){ 
System.out.print("Even");

}
else if(number  % 2 != 0){
System.out.print("ODD");
}
else{
System.out.print("INVALID");
}

}
}