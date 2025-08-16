
package Lec3_Exercise;
import java.util.Scanner;
public class Exercise2 {
    public static void main(String args[]){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name;
        name = keyboard.nextLine();
        System.out.print("Enter your age: ");
        int age = keyboard.nextInt();
        System.out.println("hello "+name+", you are "+age+" years old");
    }
}
