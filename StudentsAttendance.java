/*
    prompt a user to "Enter attendance in percentage: "
    store a number in a variable

    prompt a user to "Enter a score: "
    store a number in a variable

    Use a condition statement to check 
    IF percentage is greater than or equal to 75
    Check if average is greater than or equal to 75
    if true, DISPLAY "ELIGIBLE"
    DISPLAY "NOT ELIGIBLE" if not.
  */

import java.util.Scanner;

public class StudentsAttendance{
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter Students attendance: ");
int percentage = scanner.nextInt();

System.out.print("Enter Students Average Score: ");
int average = scanner.nextInt();

if(percentage >= 75 && average >= 75 ){
System.out.print("Eligible");
}
else{
System.out.print("Not Eligible");
}

}
}