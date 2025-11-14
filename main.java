import java.util.Scanner;

public class NumberCalculator {
   public static double calcNum( double num){
      return num+8.5;
      }

   
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      double inputVal;
      double result;
      
      inputVal = scnr.nextDouble();
      
      result = calcNum(inputVal);
      
      System.out.printf("%.2f\n", result);
   }
}
