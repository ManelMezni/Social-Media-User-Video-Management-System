package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.UserSM;
import model.Video;

/**
 * Interactive text-menu front-end for the Social Media User/Video system.
 * The original {@link Main} class is kept as a scripted demo; this class
 * lets you drive the same model interactively instead.
 */
public class App {

    private static final Scanner sc = new Scanner(System.in);
    private static final List<UserSM> users = new ArrayList<>();
    private static final List<Video> videos = new ArrayList<>();

    public static void main(String[] args) {
        UserSM.setNbPubInit(readInt("Initial publications array size for new users: "));

        boolean running = true;
        while (running) {
            System.out.println("\n=== Social Media User/Video Management ===");
            System.out.println("1) Create a user");
            System.out.println("2) Post a video");
            System.out.println("3) Like / dislike a video");
            System.out.println("4) Show a user's profile");
            System.out.println("0) Quit");
            System.out.print("> ");
            switch (sc.nextLine().trim()) {
                case "1" -> createUser();
                case "2" -> postVideo();
                case "3" -> reactToVideo();
                case "4" -> showProfile();
                case "0" -> running = false;
                default -> System.out.println("Not a valid option.");
            }
        }
        System.out.println("Bye!");
    }

    private static void createUser() {
        System.out.print("User id: ");
        String id = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        users.add(new UserSM(id, email));
        System.out.println("User created.");
    }

    private static void postVideo() {
        if (users.isEmpty()) {
            System.out.println("Create a user first.");
            return;
        }
        listUsers();
        UserSM u = users.get(readInt("Which user number is posting? ") - 1);
        System.out.print("Video title: ");
        String titre = sc.nextLine().trim();
        System.out.print("Date/time, format dd/MM/yyyy HH:mm:ss: ");
        String date = sc.nextLine().trim();
        videos.add(new Video(u, titre, date));
        System.out.println("Video posted.");
    }

    private static void reactToVideo() {
        if (videos.isEmpty()) {
            System.out.println("No videos yet.");
            return;
        }
        for (int i = 0; i < videos.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + videos.get(i));
        }
        Video v = videos.get(readInt("Which video number? ") - 1);
        System.out.print("Like it? (y/n): ");
        v.aimer(sc.nextLine().trim().equalsIgnoreCase("y"));
        System.out.println("Updated: " + v);
    }

    private static void showProfile() {
        if (users.isEmpty()) {
            System.out.println("Create a user first.");
            return;
        }
        listUsers();
        UserSM u = users.get(readInt("Which user number? ") - 1);
        System.out.println(u);
    }

    private static void listUsers() {
        System.out.println("Users:");
        for (int i = 0; i < users.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + users.get(i).getId() + " (" + users.get(i).getEmail() + ")");
        }
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(sc.nextLine().trim());
    }
}
