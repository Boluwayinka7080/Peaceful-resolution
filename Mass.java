import java.util.Scanner;
public class Mass{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter weight in pounds");
        int weight = input.nextInt();

        System.out.print("Enter height in inches");
        int height = input.nextInt();

        1 pounds = 0.45359237 kilograms;
        1 inch = 0.0254 metres;
        int BMI = weight/(height * height); 

        System.out.print("The weight is " + weight * 1 pounds);
        System.out.print("The height is " + height * 1 inch);
        System.out.print("The BMI is " + BMI);
        







}}
