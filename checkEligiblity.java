import java.util.Scanner;

public class checkEligiblity {
    public static void checkEligible(int age){
        if (age >= 18){
            System.out.println("Eligible for vote");
        } else {
            System.out.println("Not Eligible");
        }
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int age = scn.nextInt();

        checkEligible(age);
    }
}