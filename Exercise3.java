
package Lec3_Exercise;
import java.util.Scanner;
public class Exercise3 {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter 1st integers number: ");
        int n1 = s.nextInt();
        System.out.print("Enter 2nd integers number: ");
        int n2 = s.nextInt();
        int sum =n1+n2;
        System.out.println("Sum of the two number: "+sum);
    }
}
