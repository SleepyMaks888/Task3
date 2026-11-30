package controllers;

import console.InputHelper;
import models.Customer;
import models.Game;
import models.Platform;
import models.Purchase;
import services.CustomerService;
import services.GameService;
import services.PlatformService;
import services.PurchaseService;

import java.time.LocalDate;
import java.util.List;

public class PurchaseController implements ControllerInterface {
    private final PurchaseService purchaseService;
    private final GameService gameService;
    private final CustomerService customerService;
    private final PlatformService platformService;
    private final InputHelper input;

    public PurchaseController(PurchaseService purchaseService,
                              GameService gameService,
                              CustomerService customerService,
                              PlatformService platformService,
                              InputHelper input) {
        this.purchaseService = purchaseService;
        this.gameService = gameService;
        this.customerService = customerService;
        this.platformService = platformService;
        this.input = input;
    }

    @Override
    public void showMenu() {
        while (true) {
            System.out.println();
            System.out.println("=== Покупки ===");
            System.out.println("1. Создать (совершить покупку)");
            System.out.println("2. Посмотреть по id");
            System.out.println("3. Посмотреть все");
            System.out.println("4. Изменить");
            System.out.println("5. Удалить");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");

            String choice = input.readLine();
            if (choice == null) continue;

            switch (choice) {
                case "1": create(); break;
                case "2": read(); break;
                case "3": readAll(); break;
                case "4": update(); break;
                case "5": delete(); break;
                case "0": return;
                default: System.out.println("Нет такого пункта меню");
            }
        }
    }

    @Override
    public void create() {
        Integer customerId = input.readId("Введите id покупателя");
        if (customerId == null) return;

        Integer gameId = input.readId("Введите id игры");
        if (gameId == null) return;

        Integer platformId = input.readId("Введите id платформы");
        if (platformId == null) return;

        Purchase purchase = new Purchase(customerId, gameId, platformId,
                LocalDate.now().toString(), 0);

        String error = purchaseService.makePurchase(purchase);
        if (error != null) {
            System.out.println(error);
            return;
        }
        System.out.println("Объект создан:");
        printPurchase(purchase);
        readAll();
    }

    @Override
    public void read() {
        Integer id = input.readId("Введите id покупки");
        if (id == null) return;
        Purchase purchase = purchaseService.getById(id);
        if (purchase == null) {
            System.out.println("Покупка не найдена");
        } else {
            printPurchase(purchase);
        }
    }

    @Override
    public void readAll() {
        List<Purchase> purchases = purchaseService.getAll();
        if (purchases.isEmpty()) {
            System.out.println("Список покупок пуст");
            return;
        }
        System.out.println("--- Список покупок ---");
        for (Purchase purchase : purchases) {
            printPurchase(purchase);
        }
    }

    @Override
    public void update() {
        Integer id = input.readId("Введите id покупки");
        if (id == null) return;
        Purchase purchase = purchaseService.getById(id);
        if (purchase == null) {
            System.out.println("Покупка не найдена");
            return;
        }

        Integer customerId = input.readId("Введите новый id покупателя");
        if (customerId == null) return;

        Integer gameId = input.readId("Введите новый id игры");
        if (gameId == null) return;

        Integer platformId = input.readId("Введите новый id платформы");
        if (platformId == null) return;

        purchase.setCustomerId(customerId);
        purchase.setGameId(gameId);
        purchase.setPlatformId(platformId);
        purchaseService.update(purchase);
        System.out.println("Объект изменён:");
        printPurchase(purchase);
        readAll();
    }

    @Override
    public void delete() {
        Integer id = input.readId("Введите id покупки");
        if (id == null) return;
        Purchase purchase = purchaseService.getById(id);
        if (purchase == null) {
            System.out.println("Покупка не найдена");
            return;
        }
        purchaseService.delete(id);
        System.out.println("Объект удалён");
        readAll();
    }

    private void printPurchase(Purchase purchase) {
        Customer customer = customerService.getById(purchase.getCustomerId());
        Game game = gameService.getById(purchase.getGameId());
        Platform platform = platformService.getById(purchase.getPlatformId());

        String customerName = customer == null ? "не найден" : customer.getName();
        String gameName = game == null ? "не найдена" : game.getTitle();
        String platformName = platform == null ? "не найдена"
                : platform.getName() + " " + platform.getModel();

        System.out.println("id=" + purchase.getId()
                + ", покупатель=" + customerName + " (id=" + purchase.getCustomerId() + ")"
                + ", игра=" + gameName + " (id=" + purchase.getGameId() + ")"
                + ", платформа=" + platformName + " (id=" + purchase.getPlatformId() + ")"
                + ", дата=" + purchase.getPurchaseDate()
                + ", сумма=" + purchase.getAmount() + " руб");
    }
}