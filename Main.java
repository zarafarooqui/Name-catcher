import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        String[] names = {"Ali", "Sara", "Ahmed", "Zara", "Ayesha"};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name to search: ");
        String searchName = sc.nextLine();

        Arrays.stream(names)
              .filter(name -> name.equalsIgnoreCase(searchName))
              .findFirst()
              .ifPresentOrElse(
                  n -> System.out.println("Name found!"),
                  () -> System.out.println("Name not found!")
              );

        sc.close();
    }
}
