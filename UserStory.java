import java.util.Scanner;

public class UserStory {

  private String[] names;
  private int[] likes;

  public UserStory(String namesFile, String likesFile) {
    this.names = FileReader.toStringArray(namesFile);
    this.likes = FileReader.toIntArray(likesFile);
  }

  // other methods
  // find game with the most likes
  // standard algorithms for the max
public String findMostLikes() {
        if (likes == null || likes.length == 0) {
            return "No data available to find the most liked game.";
        }

        // Start by assuming the first element has the most likes
        int maxLikes = likes[0];
        int maxIndex = 0;

        // Iterate through the rest of the array starting from the second element (index 1)
        for (int i = 1; i < likes.length; i++) {
            // If the current element has more likes than the current maximum
            if (likes[i] > maxLikes) {
                // Update the maximum likes value
                maxLikes = likes[i];
                // Store the index where the maximum was found
                maxIndex = i;
            }
        }

    // This is the final return statement:
    return "The most popular game with the most likes is \"" + names[maxIndex] + 
           "\" with " + maxLikes + " likes.";
}
  public String toString() {
    String result = "This is a list of Roblox Games in order of popularity: \n";
    for (int i = 0; i < names.length; i++) {
      result += "Game name: " + names[i] + " - Likes: " + likes[i];
         result += "\n"; // new line
    }

    result += "\n" + findMostLikes();
    // add the best game here
    return result;
    }
  }