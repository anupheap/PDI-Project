import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        System.out.print("\033[H\033[2J");
        System.out.println("Inventory");
        System.out.println("1: Stock Entry");
        System.out.println("2: Stock Changes");
        System.out.print("Please Select an option:");

        Scanner scanner = new Scanner(System.in);
        int menuOptions = scanner.nextInt();
        scanner.close();

        if (menuOptions == 1) {
            System.out.print("\033[H\033[2J");
            System.out.println("Stock Entry");
            
        }
        if (menuOptions == 2){
            System.out.print("\033[H\033[2J");
            System.out.println("Stock Changes");
            
        }
    }
}
