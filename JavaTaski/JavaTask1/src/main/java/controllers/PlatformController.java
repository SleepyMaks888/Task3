package controllers;

import console.InputHelper;
import models.Platform;
import services.PlatformService;
import services.PurchaseService;

import java.util.List;

public class PlatformController implements ControllerInterface {
    private final PlatformService platformService;
    private final PurchaseService purchaseService;
    private final InputHelper input;

    public PlatformController(PlatformService platformService,
                              PurchaseService purchaseService,
                              InputHelper input) {
        this.platformService = platformService;
        this.purchaseService = purchaseService;
        this.input = input;
    }

    @Override
    public void showMenu() {
        while (true) {
            System.out.println();
            System.out.println("=== Платформы ===");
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

    @Override
    public void create() {
        String name = input.readEnglishName("Введите название платформы (PS4, PS5)");
        if (name == null) return;

        String model = input.readEnglishName("Введите модель (Fat, Slim, Pro)");
        if (model == null) return;

        Integer releaseYear = input.readInt("Введите год выпуска", 1994, 2100);
        if (releaseYear == null) return;

        Platform platform = new Platform(name, model, releaseYear);
        platformService.create(platform);
        System.out.println("Объект создан:");
        System.out.println(platform);
        readAll();
    }

    @Override
    public void read() {
        Integer id = input.readId("Введите id платформы");
        if (id == null) return;
        Platform platform = platformService.getById(id);
        if (platform == null) {
            System.out.println("Платформа не найдена");
        } else {
            System.out.println(platform);
        }
    }

    @Override
    public void readAll() {
        List<Platform> platforms = platformService.getAll();
        if (platforms.isEmpty()) {
            System.out.println("Список платформ пуст");
            return;
        }
        System.out.println("--- Список платформ ---");
        for (Platform platform : platforms) {
            System.out.println(platform);
        }
    }

    @Override
    public void update() {
        Integer id = input.readId("Введите id платформы");
        if (id == null) return;
        Platform platform = platformService.getById(id);
        if (platform == null) {
            System.out.println("Платформа не найдена");
            return;
        }

        String name = input.readEnglishName("Введите новое название платформы");
        if (name == null) return;

        String model = input.readEnglishName("Введите новую модель");
        if (model == null) return;

        Integer releaseYear = input.readInt("Введите новый год выпуска", 1994, 2100);
        if (releaseYear == null) return;

        platform.setName(name);
        platform.setModel(model);
        platform.setReleaseYear(releaseYear);
        platformService.update(platform);
        System.out.println("Объект изменён:");
        System.out.println(platform);
        readAll();
    }

    @Override
    public void delete() {
        Integer id = input.readId("Введите id платформы");
        if (id == null) return;
        Platform platform = platformService.getById(id);
        if (platform == null) {
            System.out.println("Платформа не найдена");
            return;
        }
        if (purchaseService.hasPurchasesWithPlatform(id)) {
            System.out.println("Нельзя удалить платформу: есть покупки на неё");
            return;
        }
        platformService.delete(id);
        System.out.println("Объект удалён");
        readAll();
    }
}