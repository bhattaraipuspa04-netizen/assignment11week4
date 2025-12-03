import java.util.Scanner;

/**
 * Write a description of class ques11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques11
{
    public static void main(String[] args) {

        Scanner a = new Scanner(System.in);

        System.out.println("Enter age group (child/adult/senior): ");
        String ageGroup = a.nextLine().toLowerCase();

        System.out.println("Enter movie language (nepali/hindi/english): ");
        String language = a.nextLine().toLowerCase();

        System.out.println("Are you a student? (yes/no): ");
        String student = a.nextLine().toLowerCase();

        System.out.println("Is it a festival day? (yes/no): ");
        String festival = a.nextLine().toLowerCase();

        double price = 0;
        if (ageGroup.equals("child")) {
            price = 150;
        } 
        else if (ageGroup.equals("adult")) {
            price = 250;
        } 
        else if (ageGroup.equals("senior")) {
            price = 200;
        } 
        else {
            System.out.println("Invalid age group!");
            return;
        }
        if (language.equals("hindi")) {
            price += 50;
        } 
        else if (language.equals("english")) {
            price += 100;
        }
        if (student.equals("yes")) {
            price = price - (price * 0.20);
        }
        if (festival.equals("yes")) {
            price = price - (price * 0.15);
        }
        System.out.println("Final Ticket Price: Rs. " + price);
}
}