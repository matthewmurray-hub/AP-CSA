import java.util.Scanner;
public class App {

    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        int x = 5;
        double y = 5.1;
        boolean z = true;  
        char wChat = 'q';

        System.out.println(x + y);
        
        Scanner s1 = new Scanner(System.in);
        System.out.print("please enter your name below:");
        String userName = s1.nextLine();
        System.out.println("whats up beast, otherwise known as " + userName);
        System.out.print("Do enter your favorite number below: ");
        int userNum = s1 .nextInt();
        System.out.print("Ur favorite number just so happens to be " + userNum + ", which is a great number if i do say so myself.");
        System.out.print("What is your GPA?");
        double userNum2 = s1.nextDouble();
        System.out.print("A " + userNum2 + " GPA is pretty nerdy twin.");
        s1.nextLine();
        System.out.print("What's your last name?");
        String userName2 = s1.nextLine();
        System.out.print("Your last name is " + userName2);



    }
}
