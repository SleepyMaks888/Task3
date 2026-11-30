package controllers;

import console.InputHelper;
import models.Game;
import models.Platform;
import services.GameService;
import services.PlatformService;
import services.PurchaseService;

import java.util.ArrayList;
import java.util.List;

public class GameController implements ControllerInterface {
    private final GameService gameService;
    private final PurchaseService purchaseService;
    private final PlatformService platformService;
    private final InputHelper input;

    public GameController(GameService gameService,
                          PurchaseService purchaseService,
                          PlatformService platformService,
                          InputHelper input) {
        this.gameService = gameService;
        this.purchaseService = purchaseService;
        this.platformService = platformService;
        this.input = input;
    }

    @Override
    public void showMenu() {
        while (true) {
            System.out.println();
            System.out.println("=== Игры ===");
            System.out.println("1. Создать");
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

    private List<Integer> collectAllPlatformIds() {
        List<Integer> ids = new ArrayList<>();
        for (Platform platform : platformService.getAll()) {
            ids.add(platform.getId());
        }
        return ids;
    }

    @Override
    public void create() {
        String title = input.readEnglishName("Введите название игры");
        if (title == null) return;

        String genre = input.readEnglishName("Введите жанр игры");
        if (genre == null) return;

        Integer releaseYear = input.readInt("Введите год выпуска", 1994, 2100);
        if (releaseYear == null) return;

        String error = gameService.validateYear(releaseYear);
        if (error != null) {
            System.out.println(error);
            return;
        }

        String editionType = input.readEditionType();
        if (editionType == null) return;

        Double price = input.readDouble("Введите цену", 0, 999999);
        if (price == null) return;

        Boolean inStock = input.readBoolean("Игра в наличии?");
        if (inStock == null) return;

        List<Integer> platformIds = collectAllPlatformIds();
        Game game = new Game(title, genre, releaseYear, editionType, price, inStock, platformIds);
        gameService.create(game);
        System.out.println("Объект создан:");
        System.out.println(game);
        readAll();
    }

    @Override
    public void read() {
        Integer id = input.readId("Введите id игры");
        if (id == null) return;
        Game game = gameService.getById(id);
        if (game == null) {
            System.out.println("Игра не найдена");
        } else {
            System.out.println(game);
        }
    }

    @Override
    public void readAll() {
        List<Game> games = gameService.getAll();
        if (games.isEmpty()) {
            System.out.println("Список игр пуст");
            return;
        }
        System.out.println("--- Список игр ---");
        for (Game game : games) {
            System.out.println(game);
        }
    }

    @Override
    public void update() {
        Integer id = input.readId("Введите id игры");
        if (id == null) return;
        Game game = gameService.getById(id);
        if (game == null) {
            System.out.println("Игра не найдена");
            return;
        }

        String title = input.readEnglishName("Введите новое название игры");
        if (title == null) return;

        String genre = input.readEnglishName("Введите новый жанр игры");
        if (genre == null) return;

        Integer releaseYear = input.readInt("Введите новый год выпуска", 1994, 2100);
        if (releaseYear == null) return;

        String error = gameService.validateYear(releaseYear);
        if (error != null) {
            System.out.println(error);
            return;
        }

        String editionType = input.readEditionType();
        if (editionType == null) return;

        Double price = input.readDouble("Введите новую цену", 0, 999999);
        if (price == null) return;

        Boolean inStock = input.readBoolean("Игра в наличии?");
        if (inStock == null) return;

        game.setTitle(title);
        game.setGenre(genre);
        game.setReleaseYear(releaseYear);
        game.setEditionType(editionType);
        game.setPrice(price);
        game.setInStock(inStock);
        game.setPlatformIds(collectAllPlatformIds());
        gameService.update(game);
        System.out.println("Объект изменён:");
        System.out.println(game);
        readAll();
    }

    @Override
    public void delete() {
        Integer id = input.readId("Введите id игры");
        if (id == null) return;
        Game game = gameService.getById(id);
        if (game == null) {
            System.out.println("Игра не найдена");
            return;
        }
        if (purchaseService.hasPurchasesWithGame(id)) {
            System.out.println("Нельзя удалить игру: она есть в покупках");
            return;
        }
        gameService.delete(id);
        System.out.println("Объект удалён");
        readAll();
    }
}