import java.util.Scanner;
public class Divisible{
    
   public static void main(String[]args){ 
        
    Scanner input = new Scanner(System.in);  
    System.out.print("Enter any integer of choice: ");
    int number = input.nextInt();


    if(number % 3 == 0){
        System.out.println("Number is divisble by 3");
       }
    else{
        System.out.println("Number not divisble 3");
     }





    }
 }
