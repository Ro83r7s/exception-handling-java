
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Exception = An event that interrupts the normal flow of a program
        // (Dividing by zero, file not found, mismatch input type)
        // Surround any dangerous code with a try{} block
        // try{}, catch{}, finally{}

        //example of dangerous code, because it interrupts my code:
       // System.out.println(1 / 0);

        //Creating scanner outside the try block
        //Scanner scanner = new Scanner(System.in);

        //creating try block, and then catch block
        try (Scanner scanner = new Scanner(System.in)) { // java will automatic close scanner
            System.out.println("Enter number: ");
            //creating a local variable of int:
            int number = scanner.nextInt();
            //outputting the number:
            System.out.println(number);
        }
        //catching another input exception:
        catch(InputMismatchException e){
            System.out.println("Invalid input, expecting number");
        }
        //Catching exceptions: ArithmeticException is a type,
        // and we are setting up an arithmetic exception "e" for a nickname
        catch(ArithmeticException e){ //if we encounter this exception
            // then we can take a different course of action instead
            // of interruption the program
            System.out.println("You CAN'T divide by zero!");
        }
        //can catch all statements but this is not a good practise (Windows error "Something went wrong"):
        catch(Exception e){
            //Catching all exceptions acts as some sort of SAFETY NET
            System.out.println("Something went wrong");
        }
        //finally is quite often used for cleanup - cleaning up your program
        finally{
            System.out.println("This always executes!");
        }
    }
}
