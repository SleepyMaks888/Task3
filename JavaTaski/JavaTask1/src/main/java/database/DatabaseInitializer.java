package database;

import models.Customer;
import models.Game;
import models.Platform;
import models.Purchase;
import services.CustomerService;
import services.GameService;
import services.PlatformService;
import services.PurchaseService;

import java.util.ArrayList;
import java.util.List;

public class DatabaseInitializer {

    public static void init(GameService gameService,
                            PlatformService platformService,
                            CustomerService customerService,
                            PurchaseService purchaseService) {

        if (!platformService.getAll().isEmpty()) {
            System.out.println("[DatabaseInitializer] База данных уже содержит данные. Генерация пропущена.");
            return;
        }

        generatePlatforms(platformService);
        generateGames(gameService, platformService);
        generateCustomers(customerService);
        generatePurchases(purchaseService);
    }

    private static List<Integer> collectAllPlatformIds(PlatformService platformService) {
        List<Integer> ids = new ArrayList<>();
        for (Platform platform : platformService.getAll()) {
            ids.add(platform.getId());
        }
        return ids;
    }

    private static void generateGames(GameService gameService,
                                      PlatformService platformService) {
        List<String> titles = new ArrayList<>();
        titles.add("Silent Hill Townfall");
        titles.add("Mortal Shell 2");
        titles.add("Clair Obscur Expedition 33");
        titles.add("Death Stranding 2 On The Beach");
        titles.add("Elden Ring");
        titles.add("NieR Automata");
        titles.add("Resident Evil 7");
        titles.add("Little Nightmares 2");
        titles.add("The Witcher 3: Wild Hunt");
        titles.add("Assassin's Creed 2");

        List<String> genres = new ArrayList<>();
        genres.add("horror");
        genres.add("souls-like");
        genres.add("turn-based RPG");
        genres.add("action-adventure");
        genres.add("souls-like");
        genres.add("action/RPG");
        genres.add("horror");
        genres.add("horror");
        genres.add("action RPG");
        genres.add("action-adventure");

        List<Integer> years = new ArrayList<>();
        years.add(2026);
        years.add(2026);
        years.add(2025);
        years.add(2024);
        years.add(2022);
        years.add(2018);
        years.add(2017);
        years.add(2019);
        years.add(2015);
        years.add(2016);

        List<String> editions = new ArrayList<>();
        editions.add("Standard");
        editions.add("Deluxe");
        editions.add("Standard");
        editions.add("Ultimate");
        editions.add("Ultimate");
        editions.add("Standard");
        editions.add("Standard");
        editions.add("Deluxe");
        editions.add("Ultimate");
        editions.add("Deluxe");

        List<Double> prices = new ArrayList<>();
        prices.add(4000.0);
        prices.add(6999.0);
        prices.add(5500.0);
        prices.add(12999.0);
        prices.add(25800.0);
        prices.add(3700.0);
        prices.add(2500.0);
        prices.add(2000.0);
        prices.add(40000.0);
        prices.add(5999.0);

        List<Boolean> inStock = new ArrayList<>();
        inStock.add(true);
        inStock.add(true);
        inStock.add(false);
        inStock.add(true);
        inStock.add(true);
        inStock.add(false);
        inStock.add(false);
        inStock.add(true);
        inStock.add(false);
        inStock.add(true);

        List<Integer> allPlatformIds = collectAllPlatformIds(platformService);

        for (int i = 0; i < titles.size(); i++) {
            Game game = new Game(
                    titles.get(i),
                    genres.get(i),
                    years.get(i),
                    editions.get(i),
                    prices.get(i),
                    inStock.get(i),
                    new ArrayList<>(allPlatformIds)
            );
            gameService.create(game);
        }
    }

    private static void generatePlatforms(PlatformService platformService) {
        List<String> names = new ArrayList<>();
        names.add("PS4");
        names.add("PS4");
        names.add("PS5");
        names.add("PS5");
        names.add("PS5");

        List<String> models = new ArrayList<>();
        models.add("Slim");
        models.add("Pro");
        models.add("Fat");
        models.add("Slim");
        models.add("Pro");

        List<Integer> years = new ArrayList<>();
        years.add(2016);
        years.add(2016);
        years.add(2020);
        years.add(2023);
        years.add(2023);

        for (int i = 0; i < names.size(); i++) {
            Platform platform = new Platform(names.get(i), models.get(i), years.get(i));
            platformService.create(platform);
        }
    }

    private static void generateCustomers(CustomerService customerService) {
        // без изменений
        List<String> names = new ArrayList<>();
        names.add("Иван Петров");
        names.add("Анна Смирнова");
        names.add("Пётр Иванов");
        names.add("Мария Козлова");
        names.add("Сергей Новиков");
        names.add("Елена Морозова");
        names.add("Алексей Волков");
        names.add("Ольга Соколова");
        names.add("Дмитрий Лебедев");
        names.add("Наталья Кузнецова");

        List<String> emails = new ArrayList<>();
        emails.add("ivan.petrov@mail.ru");
        emails.add("anna.smirnova@yandex.ru");
        emails.add("petr.ivanov@gmail.com");
        emails.add("maria.kozlova@mail.ru");
        emails.add("sergey.novikov@yandex.ru");
        emails.add("elena.morozova@gmail.com");
        emails.add("alexey.volkov@mail.ru");
        emails.add("olga.sokolova@yandex.ru");
        emails.add("dmitry.lebedev@gmail.com");
        emails.add("natalia.kuznetsova@mail.ru");

        List<Double> balances = new ArrayList<>();
        balances.add(100000.0);
        balances.add(18000.0);
        balances.add(1200.0);
        balances.add(4500.0);
        balances.add(8000.0);
        balances.add(27000.0);
        balances.add(3300.0);
        balances.add(15000.0);
        balances.add(6000.0);
        balances.add(9500.0);

        for (int i = 0; i < names.size(); i++) {
            Customer customer = new Customer(names.get(i), emails.get(i), balances.get(i));
            customerService.create(customer);
        }
    }

    private static void generatePurchases(PurchaseService purchaseService) {
        // без изменений
        int[][] data = {
                {1, 1, 3},
                {1, 2, 3},
                {1, 4, 4},
                {1, 5, 5},
                {2, 8, 1},
                {2, 10, 2},
                {6, 5, 5},
                {8, 2, 3},
                {8, 8, 4},
                {4, 1, 3}
        };

        String[] dates = {
                "2026-01-15", "2026-02-03", "2026-02-20", "2026-03-05",
                "2026-01-22", "2026-02-11", "2026-03-10", "2026-03-14",
                "2026-03-18", "2026-03-21"
        };

        for (int i = 0; i < data.length; i++) {
            int customerId = data[i][0];
            int gameId = data[i][1];
            int platformId = data[i][2];

            Purchase purchase = new Purchase(customerId, gameId, platformId,
                    dates[i], 0);

            String error = purchaseService.makePurchase(purchase);
            if (error != null) {
                System.out.println("[DatabaseInitializer] Ошибка при создании покупки #"
                        + (i + 1) + ": " + error);
            }
        }
    }
}