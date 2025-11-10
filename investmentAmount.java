import java.util.Scanner;
public class investmentAmount{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter investment amount: ");
    double investmentAmount = input.nextDouble();

    System.out.print("Enter annual interest rate: ");
    double annualInterestAmount = input.nextDouble();

    System.out.print("Enter the number years: ");
    double years = input.nextDouble();

    double interest = 1 + annualInterestAmount;
    double time = years * 12;

    double futureInvestmentValue = investmentAmount * Math.pow (interest,time);
    System.out.print("The future investemnt value is " + futureInvestmentValue);








}







}
