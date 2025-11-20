import java.util.Scanner;

public class DataRunner {
  public static void main(String[] args) {

    UserStory us = new UserStory("names.txt", "likes.txt");

    // Use toString() method to print out all games
    System.out.println(us);
    
  }
}