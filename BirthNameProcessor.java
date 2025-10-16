import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class BirthNameProcessor {

  private File file;
  private Scanner scanner;

  public BirthNameProcessor(String filePath) throws FileNotFoundException {
    file = new File(filePath);
    scanner = new Scanner(file);
  }

  public NameRecord getNext() {
    scanner.nextLine();
    String[] nextBabyInfo = scanner.nextLine().split(",");
    String state = nextBabyInfo[0].substring(1,3);
    int year = Integer.parseInt(nextBabyInfo[1]);
    String name = nextBabyInfo[2];  // build a method that takes a string and removes the quotes by using substring
    int babyCount = Integer.parseInt(nextBabyInfo[3]);
    String sex = nextBabyInfo[4];
    return new NameRecord(state, year, name, 0);
  }
}
