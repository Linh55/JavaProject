import UI.ScannerFactory;
import UI.UIManager;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        UIManager uiManager = new UIManager();
        Scanner sc = ScannerFactory.getScanner();

        while (true){
            System.out.println("Application");
            System.out.println("Enter 1: To insert");
            System.out.println("Enter 2: To search");
            System.out.println("Enter 3: To exit");

            int choose = sc.nextInt();

            switch (choose) {
                case 1: {
                    /*
                    type = 0 => Experience
                    type = 1 => Fresher
                    type = 2 => Intern
                     */
                    int type = sc.nextInt();
                    sc.nextLine();
                    uiManager.insert(type);
                }
                case 2: {
                    System.out.print("Input employee's ID: ");
                    String id = sc.nextLine();
                    uiManager.findById(id);
                }
                case 3: {
                    return;
                }
            }

        }

    }
}