import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter the number in line:");
    int N = scanner.nextInt();
    System.out.println("Enter the number of cars:");
    int C = scanner.nextInt();
    System.out.println("Enter the number of people on cars:");
    int P = scanner.nextInt();
    if (C * P == N) {
      System.out.println("Yes");
    } else {
      System.out.println("No");
    }
    scanner.close();
  }
}