/*
  prompt a user to "Enter age: "
    store in a variable

    Use a conditional statement to check 
    IF user entry is less than or equal 12,
    DISPLAY "child" if true
    Check IF entry number is greater than or equal 13 or less than or equal to 19
    DISPLAY "teen" if true,
    Check IF entry number is greater than or equal 20 or less than or equal to 59
    DISPLAY "adult" if true,
    Check IF entry number is greater than 60
    DISPLAY "senior" if true,
*/

import java.util.Scanner;

public class Age{
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter age: ");
int age = scanner.nextInt();

if( age <= 12){
System.out.print("CHILD");
}
else if(age >=13 && age <=19){
System.out.print("TEEN");
}
else if(age >=20 && age <= 59){
System.out.print("ADULT");
}
else if (age >= 60){
System.out.print("SENIOR");
}

}
}