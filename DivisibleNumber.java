/*

    import a scanner to read input

    Prompt a user to Enter a number 
    Store the number in a Variable


    Use condition statement to check:
    IF number is divisible by 5
    DISPLAY "Divisible by 5"
    check number is divisible by 3
    DISPLAY "Divisible by 3"
    also check if number is divisible by 5 AND divisible by 3
    DISPLAY "Divisible by both"
    if not,
    DISPLAY "Not Divisible"
*/



import java.util.Scanner;

public class DivisibleNumber{
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter a number: ");
int number = scanner.nextInt();

if( number % 5 == 0 ){
System.out.print("Divisible by 5 ");
}
else if(number % 3 == 0){
System.out.print("Divisible by 3 ");
}
else if(number % 5==0 && number % 3 == 0){
System.out.print("Divisible by both ");
}
else{
System.out.print(" Not Divisible ");
}

}
}