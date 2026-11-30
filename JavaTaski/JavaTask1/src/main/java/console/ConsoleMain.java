package console;

import controllers.CustomerController;
import controllers.GameController;
import controllers.PlatformController;
import controllers.PurchaseController;
import database.DatabaseInitializer;
import services.CustomerService;
import services.GameService;
import services.PlatformService;
import services.PurchaseService;
import repositories.jdbc.CustomerRepositoryJdbc;
import repositories.jdbc.GameRepositoryJdbc;
import repositories.jdbc.PlatformRepositoryJdbc;
import repositories.jdbc.PurchaseRepositoryJdbc;

import java.util.Scanner;

public class ConsoleMain {

    public static void main(String[] args) {
        GameRepositoryJdbc gameRepository = new GameRepositoryJdbc();
        PlatformRepositoryJdbc platformRepository = new PlatformRepositoryJdbc();
        CustomerRepositoryJdbc customerRepository = new CustomerRepositoryJdbc();
        PurchaseRepositoryJdbc purchaseRepository = new PurchaseRepositoryJdbc();


        GameService gameService = new GameService(gameRepository);
        PlatformService platformService = new PlatformService(platformRepository);
        CustomerService customerService = new CustomerService(customerRepository);
        PurchaseService purchaseService = new PurchaseService(
                purchaseRepository, gameService, customerService, platformService);

        DatabaseInitializer.init(gameService, platformService, customerService, purchaseService);

        Scanner scanner = new Scanner(System.in, "UTF-8");
        InputHelper input = new InputHelper(scanner);

        GameController gameController = new GameController(
                gameService, purchaseService, platformService, input);
        PlatformController platformController = new PlatformController(platformService, purchaseService, input);
        CustomerController customerController = new CustomerController(customerService, purchaseService, input);
        PurchaseController purchaseController = new PurchaseController(
                purchaseService, gameService, customerService, platformService, input);

        while (true) {
            System.out.println();
            System.out.println("=========================================");
            System.out.println("  МАГАЗИН ИГР ДЛЯ PS4 / PS5");
            System.out.println("=========================================");
            System.out.println("1. Игры");
            System.out.println("2. Платформы");
            System.out.println("3. Покупатели");
            System.out.println("4. Покупки");
            System.out.println("0. Выход");
            System.out.print("Выберите раздел: ");

            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                gameController.showMenu();
            } else if (choice.equals("2")) {
                platformController.showMenu();
            } else if (choice.equals("3")) {
                customerController.showMenu();
            } else if (choice.equals("4")) {
                purchaseController.showMenu();
            } else if (choice.equals("0")) {
                System.out.println("Выход. До встречи!");
                return;
            } else {
                System.out.println("Нет такого пункта меню");
            }
        }
    }
}