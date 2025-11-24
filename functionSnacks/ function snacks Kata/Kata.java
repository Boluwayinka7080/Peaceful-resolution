public class Kata{
    public static boolean isEven(int number){
    if (number % 2 == 0) {
        return true;
    }else{
        return false;
        }
}

    public static boolean isPrimeNumber(int number){
    if(number > 2 && number % 2 != 0){
        return true;
    }else{
        return false;
         }
 }

    public static int subtract(int firstNumber,int secondNumber){
    if(firstNumber > secondNumber){
        return (firstNumber - secondNumber);
    }else{
        return(secondNumber - firstNumber);
         }
 }

    
    public static float divide(int firstNumber,int secondNumber){
    float results = 0;
    if(secondNumber == 0){
        return 0;
        }else{
        results = (float)firstNumber / (float)secondNumber;
        return results; 
            }
        
  }    

    
    public static int factorOf(int number){
        int result = 0;
        for(int count = 1; count <= number/2; count++){
            if(number % count == 0){
                result+=1;
            }
        }

        return result;
         }

    public static boolean isSquare(int integer){
        double result = (Math.sqrt(integer) * 10) % 10;
    if(result == 0){
        return true;
    }else{
        return false;
        }

        }

    public static long squareOf(int number){
        long result = number * number;
        return result;
             }

    public static long factorialOf(int number){
        int result = 1;
    for(int count = 1; count <= number;count++){

            result *= count;
        }
    return result;
            }

    public static boolean isPalindrome(int number){
        int firstNumber = number / 10000;
        int secondNumber = number / 1000 % 10;
        int thirdNumber = number / 100 % 10;
        int fourthNumber = number / 10 % 10;
        int fifthNumber = number % 10;
      if(firstNumber == fifthNumber && secondNumber == fourthNumber){
        return true;
        }else{
        return false;
            }
       }
}
