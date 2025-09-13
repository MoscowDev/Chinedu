

  /*  import a scanner to read input

    prompt a user to "Enter account balance: "
    store the entry in a variable 
    READ balance

    Use a condition statement to check 
    IF balance is less than 100. if true,
    DISPLAY "LOW"
    check also, if balance is greater
    than 100 AND less than or equal to 1000
    DISPLAY "MEDIUM"
    otherwise,
    DISPLAY "HIGH"

*/


import java.util.Scanner;

public class BankAccount{
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter account balance: ");
int balance = scanner.nextInt();

if(balance < 100){
System.out.print("LOW");
}
else if(balance >100 && balance <=1000 ){
System.out.print("MEDIUM");
}
else{
System.out.print("HIGH");
}

}
}