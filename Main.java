import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

/*A simplified search engine that takes in keywords from standard input and finds the corresponding url(s). The search results are then printed to the console.*/

public final class Main {
  static HashMap<String, ArrayList<String>> a = new HashMap<>();
  public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    try {
      System.out.println("File Name Pls");
      String fileName = s.next();
      File inFile = new File(fileName);
      Scanner g = new Scanner(inFile);
      loadFile(g);
    } catch (ArrayIndexOutOfBoundsException e) {
      System.err.println("Invalid File Name");
      return;
    } catch (FileNotFoundException e) {
      System.err.println("File Not Found");
      return;
    }
    while (true) { // reads true the file
      System.out.println("\nSearch: ");
      performSearch(s.next());
    }
  }
  
  private static void performSearch(String s) {
    if (a.containsKey(s)) {
      for (String i : a.get(s)) System.out.println(i);
    }
  }
  
  private static void addUrl(String[] words, String url) {
    for (String i : words) {
      ArrayList<String> urls = new ArrayList<>();
      if (a.containsKey(i)) {
        urls = a.get(i);
        urls.add(url);
        a.put(i,urls);
      } else {
        urls.add(url);
        a.put(i,urls);
      }
    }
  }
  
  private static void loadFile(Scanner s) {
    String url = ""; String line;
    int numUrls = 0;
    System.out.println("Loading...");
    while (s.hasNextLine()) {
      line = s.nextLine();
      if (line.contains(" ")) {
        String[] words = line.split(" ");
        addUrl(words, url);
      } else {
        url = line;
      }
    }
    System.out.println("Successfully loaded " + a.size() + " keywords!");
  }
}
