package servlets;

import models.Purchase;
import services.CustomerService;
import services.GameService;
import services.PlatformService;
import services.PurchaseService;
import repositories.jdbc.CustomerRepositoryJdbc;
import repositories.jdbc.GameRepositoryJdbc;
import repositories.jdbc.PlatformRepositoryJdbc;
import repositories.jdbc.PurchaseRepositoryJdbc;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/purchases")
public class PurchaseServlet extends HttpServlet {
    private final GameService gameService = new GameService(new GameRepositoryJdbc());
    private final CustomerService customerService = new CustomerService(new CustomerRepositoryJdbc());
    private final PlatformService platformService = new PlatformService(new PlatformRepositoryJdbc());
    private final PurchaseService purchaseService = new PurchaseService(
            new PurchaseRepositoryJdbc(), gameService, customerService, platformService);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        List<Purchase> purchases = purchaseService.getAll();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < purchases.size(); i++) {
            json.append(purchaseToJson(purchases.get(i)));
            if (i < purchases.size() - 1) json.append(",");
        }
        json.append("]");
        response.getWriter().print(json.toString());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        int customerId = Integer.parseInt(request.getParameter("customerId"));
        int gameId = Integer.parseInt(request.getParameter("gameId"));
        int platformId = Integer.parseInt(request.getParameter("platformId"));

        Purchase purchase = new Purchase(customerId, gameId, platformId, LocalDate.now().toString(), 0);

        String error = purchaseService.makePurchase(purchase);
        if (error != null) {
            response.setStatus(400); // Bad Request
            response.getWriter().print("{\"error\":\"" + error + "\"}");
        } else {
            response.setStatus(201);
            response.getWriter().print("{\"message\":\"Покупка совершена с ID: " + purchase.getId() + "\"}");
        }
    }

    private String purchaseToJson(Purchase p) {
        return String.format("{\"id\":%d,\"customerId\":%d,\"gameId\":%d,\"platformId\":%d,\"date\":\"%s\",\"amount\":%.2f}",
                p.getId(), p.getCustomerId(), p.getGameId(), p.getPlatformId(), p.getPurchaseDate(), p.getAmount());
    }
}