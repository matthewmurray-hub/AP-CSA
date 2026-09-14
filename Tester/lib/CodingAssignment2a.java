package Tester.lib;

import java.util.Scanner;
public class CodingAssignment2a
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Welcome to Mad Libs!");
        System.out.println("Enter the following, separated by a comma and a space:");
        System.out.println("Verb (-ed), noun, adjective, student name, adverb, food, teacher name");

        String input = keyboard.nextLine();

        String[] words = input.split(", ");

        String verb = words[0];
        String noun = words[1];
        String adjective = words[2];
        String student = words[3];
        String adverb = words[4];
        String food = words[5];
        String teacher = words[6];

        System.out.println();
        System.out.println("It was a " + adjective + " day in AP Computer Science A.");
        System.out.println(teacher + " walked into class carrying a giant " + noun + ".");
        System.out.println(student + " " + verb + " across the room while eating " + food + ".");
        System.out.println("Everyone watched " + adverb + " as the class completely fell apart.");
    }
}
