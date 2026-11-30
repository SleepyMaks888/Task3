package services;

import models.Customer;
import models.Game;
import models.Platform;
import models.Purchase;
import repositories.RepositoryInterface;

import java.util.List;

public class PurchaseService implements ServiceInterface<Purchase> {
    private final RepositoryInterface<Purchase> purchaseRepository;
    private final GameService gameService;
    private final CustomerService customerService;
    private final PlatformService platformService;

    public PurchaseService(RepositoryInterface<Purchase> purchaseRepository,
                           GameService gameService,
                           CustomerService customerService,
                           PlatformService platformService) {
        this.purchaseRepository = purchaseRepository;
        this.gameService = gameService;
        this.customerService = customerService;
        this.platformService = platformService;
    }

    @Override
    public void create(Purchase purchase) {
        purchaseRepository.create(purchase);
    }

    @Override
    public Purchase getById(int id) {
        return purchaseRepository.getById(id);
    }

    @Override
    public List<Purchase> getAll() {
        return purchaseRepository.getAll();
    }

    @Override
    public void update(Purchase purchase) {
        purchaseRepository.update(purchase);
    }

    @Override
    public void delete(int id) {
        purchaseRepository.delete(id);
    }


    public String validate(Purchase purchase) {
        Customer customer = customerService.getById(purchase.getCustomerId());
        if (customer == null) {
            return "Покупатель не найден";
        }
        Game game = gameService.getById(purchase.getGameId());
        if (game == null) {
            return "Игра не найдена";
        }
        Platform platform = platformService.getById(purchase.getPlatformId());
        if (platform == null) {
            return "Платформа не найдена";
        }

        if (game.getPlatformIds() == null
                || !game.getPlatformIds().contains(purchase.getPlatformId())) {
            return "Игра недоступна на выбранной платформе";
        }

        if (!game.getInStock()) {
            return "Игры нет в наличии";
        }

        if (customer.getBalance() < game.getPrice()) {
            return "Недостаточно средств: баланс " + customer.getBalance()
                    + ", цена " + game.getPrice();
        }

        List<Purchase> all = purchaseRepository.getAll();
        for (Purchase p : all) {
            if (p.getCustomerId() == purchase.getCustomerId()
                    && p.getGameId() == purchase.getGameId()
                    && p.getId() != purchase.getId()) {
                return "Этот покупатель уже купил эту игру";
            }
        }

        return null;
    }


    public String makePurchase(Purchase purchase) {
        String error = validate(purchase);
        if (error != null) {
            return error;
        }

        Customer customer = customerService.getById(purchase.getCustomerId());
        Game game = gameService.getById(purchase.getGameId());

        customer.setBalance(customer.getBalance() - game.getPrice());
        customerService.update(customer);

        purchase.setAmount(game.getPrice());
        purchaseRepository.create(purchase);

        return null;
    }


    public boolean hasPurchasesWithGame(int gameId) {
        for (Purchase p : purchaseRepository.getAll()) {
            if (p.getGameId() == gameId) {
                return true;
            }
        }
        return false;
    }


    public boolean hasPurchasesByCustomer(int customerId) {
        for (Purchase p : purchaseRepository.getAll()) {
            if (p.getCustomerId() == customerId) {
                return true;
            }
        }
        return false;
    }


    public boolean hasPurchasesWithPlatform(int platformId) {
        for (Purchase p : purchaseRepository.getAll()) {
            if (p.getPlatformId() == platformId) {
                return true;
            }
        }
        return false;
    }
}