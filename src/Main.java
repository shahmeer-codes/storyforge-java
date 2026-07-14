‎import java.util.Scanner;
‎
‎public class Main {
‎    public static void main(String[] args) {
‎
‎        Scanner sc = new Scanner(System.in);
‎
‎        System.out.println("\t======================================");
‎        System.out.println("\t        WELCOME TO MAD LIB GAME");
‎        System.out.println("\t======================================");
‎        System.out.println("\tFill in the blanks with your own words!");
‎        System.out.println();
‎
‎        
‎        System.out.print("Enter an adjective (a describing word, e.g., funny, beautiful, scary): ");
‎        String adjective = sc.nextLine();
‎
‎        System.out.print("Enter a color (e.g., blue, red, green): ");
‎        String color = sc.nextLine();
‎
‎        System.out.print("Enter an animal (e.g., cat, lion, elephant): ");
‎        String animal = sc.nextLine();
‎
‎        System.out.print("Enter a verb ending with 'ing' (an action, e.g., dancing, running, singing): ");
‎        String verb = sc.nextLine();
‎
‎        System.out.print("Enter a place (e.g., park, school, beach): ");
‎        String place = sc.nextLine();
‎
‎        System.out.print("Enter a noun (a person, place, or thing, e.g., chair, book, car): ");
‎        String noun = sc.nextLine();
‎
‎        System.out.print("Enter a food (e.g., pizza, burger, biryani): ");
‎        String food = sc.nextLine();
‎
‎        System.out.print("Enter an emotion (e.g., happy, excited, nervous): ");
‎        String emotion = sc.nextLine();
‎
‎        System.out.print("Enter the name of a famous person or celebrity (e.g., Cristiano Ronaldo, Shah Rukh Khan): ");
‎        String celebrity = sc.nextLine();
‎
‎        System.out.print("Enter an exclamation (something you shout, e.g., Wow!, Hooray!, Oh no!): ");
‎        String exclamation = sc.nextLine();
‎
‎        
‎        System.out.println("\n\t======================================");
‎        System.out.println("\t           YOUR MAD LIB POEM");
‎        System.out.println("\t======================================\n");
‎
‎        System.out.println("\tMy Silly Adventure \n");
‎
‎        System.out.println("Oh, what a " + adjective + " day,");
‎        System.out.println("The sky was shining " + color + " all the way.");
‎        System.out.println("A " + animal + " came " + verb + " down the street,");
‎        System.out.println("Carrying a giant " + noun + " to eat.\n");
‎
‎        System.out.println("It reached the " + place + " with a cheerful grin,");
‎        System.out.println("And shared some tasty " + food + " with everyone in.");
‎        System.out.println("I felt so " + emotion + " I started to cheer,");
‎        System.out.println("Then " + celebrity + " suddenly appeared near!\n");
‎
‎        System.out.println("\"" + exclamation + "!\" we all loudly cried,");
‎        System.out.println("As laughter echoed far and wide.");
‎        System.out.println("What a story, strange but true,");
‎        
‎
‎        sc.close();
‎    }
‎}
