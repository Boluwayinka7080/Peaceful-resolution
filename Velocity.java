import java.util.Scanner;
public class Velocity{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter starting velocity in m/s ");
    int V0 = input.nextInt();

    System.out.print("Enter ending velocity in m/s ");
    int V1 = input.nextInt();

    System.out.print("Enter time in seconds ");
    int t = input.nextInt();

    int A = (V1 - V0)/t;

    System.out.print("The average accelaeration is " + A);



}
}
