
package Lec3_Exercise;
import java.util.Scanner;
public class Exercise8 {
    public static void main(String args[]){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter your sentence: ");
        while(keyboard.hasNext()){
            String s = keyboard.next();
            System.out.println(s);
        }
    }
}
