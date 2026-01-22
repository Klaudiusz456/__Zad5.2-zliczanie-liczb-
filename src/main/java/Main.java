import java.util.Scanner;

  public class Main {
public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  
  double suma = 0;
  System.out.println("Podaj 5 liczb:");
  for (int i= 1; i<= 5; i++) {
    System.out.print("Liczba " + i + " : ");
    suma += scanner.nextDouble();
    
  }
  double srednia = suma / 5;
  System.out.println("Suma liczb: " + suma);
     System.out.println("Średnia liczb: " + srednia);
  scanner.close();
}
  }

  