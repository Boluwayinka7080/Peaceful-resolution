import java.util.Scanner;
public class Temperature{

       public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter todays temperature " );
        double degree = input.nextDouble();

       
         
        if(degree < 15){
        System.out.println("Temperature is COLD");

        }if(degree >= 15 && degree <= 30){
        System.out.println("Temperature is WARM");
 
        }if(degree > 30){
        System.out.print("Temeperature is HOT");
        } 
}


}

  
