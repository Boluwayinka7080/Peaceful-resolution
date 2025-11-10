import java.util.Scanner;
public class Range{
        public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of choice ");
   
        int number = input.nextInt();
        if(number >= 1 && number <= 100){
        System.out.print("In range");
        }else{
        System.out.print("Out of range");
        }   
   }
}
