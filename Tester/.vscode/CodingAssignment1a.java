import java.util.Scanner;

public class CodingAssignment1a {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        // Program #1
        System.out.print("Enter your name: ");
        String name = keyboard.nextLine();

        System.out.println("Hi " + name + ", welcome to AP CSA!");


        // Program #2
        System.out.print("Please give me name one: ");
        String nameOne = keyboard.nextLine();

        System.out.print("Please give me name two: ");
        String nameTwo = keyboard.nextLine();

        System.out.print("Please give me name three: ");
        String nameThree = keyboard.nextLine();

        System.out.println(nameThree + ", " + nameTwo + ", " + nameOne);


        // Program #3
        System.out.print("Enter your weight in pounds: ");
        double weight = keyboard.nextDouble();

        System.out.println("Mercury: " + weight * 0.4 + " pounds");
        System.out.println("Venus: " + weight * 0.9 + " pounds");
        System.out.println("Mars: " + weight * 0.38 + " pounds");
        System.out.println("Jupiter: " + weight * 2.3 + " pounds");
        System.out.println("Saturn: " + weight * 1.1 + " pounds");
        System.out.println("Uranus: " + weight * 0.92 + " pounds");
        System.out.println("Neptune: " + weight * 1.2 + " pounds");


        // Program #4
        System.out.print("Give me any amount of seconds: ");
        int totalSeconds = keyboard.nextInt();

        int hours = totalSeconds / 3600;
        int remainingSeconds = totalSeconds % 3600;
        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;

        System.out.println(hours + " hours, " + minutes + " minutes, "
                + seconds + " seconds.");

        keyboard.close();
    }
}
