
package Lec3_Exercise;
import java.util.Scanner;
public class Exercise5 {
    public static void main(String args[]){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Is 1+1=2 : ");
        boolean a = true;
        boolean b = keyboard.nextBoolean();
        if (a=b) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
