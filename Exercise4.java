
package Lec3_Exercise;
import java.util.Scanner;
public class Exercise4 {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter 1st float number: ");
        double n1 = s.nextDouble();
        System.out.print("Enter 2nd float number: ");
        double n2 = s.nextDouble();
        double average =(n1+n2)/2;
        System.out.println("Average of the two number: "+average);
    }
}
