
/*

    prompt a user to "Enter grade: "
    store a number in a variable

    Use conditional statement to check
    IF grade is "A" OR "B" OR "C" OR "D" THEN
    DISPLAY "PASS" if true
    but if grade is "F" THEN
    DISPLAY "FAIL"
    if not
    DISPLAY "INVALID"
   

*/


import java.util.Scanner;

public class Grade{
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter a grade: ");
String grade = scanner.nextLine();


if(grade.equals( "A") || grade.equals("B") || grade.equals("C") || grade.equals("D")){
System.out.print("PASS");
}
else if(grade.equals("F")){
System.out.print("FAIL");
}
else{
System.out.print("INVALID");
}
 
}
}