import java.util.Scanner;
public class Login{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name below ");
        String name = input.nextLine();

        System.out.print("Enter your six digits pin code ");
        int code = input.nextInt();
        
        if(name == name && code == code){
        System.out.print("Login successful");
        }else{
        System.out.print("Login failed");
        
        }



        










}
}

