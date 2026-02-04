package at.emre.technikum.config;

import at.emre.technikum.model.User;
import at.emre.technikum.service.Todo;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your email: ");
        String email = sc.nextLine();

        User u = new User(name, age, email);

        System.out.println("User: " + u.getName() + ", Email: " + u.getEmail() + ", Age: " + u.getAge());

        Todo todo = new Todo();

        int choice;
        do {
            System.out.println("What do you wish? ------- New Entry: 1, Delete certain Entry: 2, Show List: 3, Exit: 4");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> {
                    System.out.println("Enter your todo: ");
                    String text = sc.nextLine();
                    todo.add(text);
                }
                case 2 -> {
                    System.out.println("Index to delete: ");
                    int index = sc.nextInt();
                    sc.nextLine();
                    todo.delete(index);
                }
                case 3 -> {
                    System.out.println(todo.getTodos());
                }
                case 4 -> System.out.println("Bye");
                default -> System.out.println("Invalid choice");
            }

        }while(choice!=4);
    }
}
