package servlets;

import models.Game;
import services.GameService;
import services.PlatformService;
import services.PurchaseService;
import repositories.jdbc.GameRepositoryJdbc;
import repositories.jdbc.PlatformRepositoryJdbc;
import repositories.jdbc.PurchaseRepositoryJdbc;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

// Адрес, по которому мы будем стучаться в Postman (http://localhost:8080/GameStore/games)
@WebServlet("/games")
public class GameServlet extends HttpServlet {

    // Создаем сервисы (как в ConsoleMain, только теперь они живут на сервере)
    private final GameService gameService = new GameService(new GameRepositoryJdbc());
    private final PlatformService platformService = new PlatformService(new PlatformRepositoryJdbc());
    private final PurchaseService purchaseService = new PurchaseService(
            new PurchaseRepositoryJdbc(), gameService, null, platformService);

    // GET-запрос: Получить все игры или одну по ID
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String idParam = request.getParameter("id");

        if (idParam == null) {
            // Если ID не передан, отдаем список всех игр
            List<Game> games = gameService.getAll();
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < games.size(); i++) {
                json.append(gameToJson(games.get(i)));
                if (i < games.size() - 1) json.append(",");
            }
            json.append("]");
            out.print(json.toString());
        } else {
            // Если передан ID, отдаем одну игру
            Game game = gameService.getById(Integer.parseInt(idParam));
            if (game != null) {
                out.print(gameToJson(game));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND); // 404
                out.print("{\"error\":\"Игра не найдена\"}");
            }
        }
    }

    // POST-запрос: Создать новую игру
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        String title = request.getParameter("title");
        String genre = request.getParameter("genre");
        int year = Integer.parseInt(request.getParameter("year"));
        String edition = request.getParameter("edition");
        double price = Double.parseDouble(request.getParameter("price"));
        boolean inStock = Boolean.parseBoolean(request.getParameter("inStock"));

        Game game = new Game(title, genre, year, edition, price, inStock, null);
        gameService.create(game);

        response.setStatus(HttpServletResponse.SC_CREATED); // 201
        response.getWriter().print("{\"message\":\"Игра создана с ID: " + game.getId() + "\"}");
    }

    // PUT-запрос: Обновить игру
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        String idParam = request.getParameter("id");
        if (idParam == null) {
            response.setStatus(400);
            response.getWriter().print("{\"error\":\"Не передан id\"}");
            return;
        }

        Game game = gameService.getById(Integer.parseInt(idParam));
        if (game == null) {
            response.setStatus(404);
            response.getWriter().print("{\"error\":\"Игра не найдена\"}");
            return;
        }

        // Проверяем каждое поле: если оно передано, то меняем
        if (request.getParameter("title") != null) game.setTitle(request.getParameter("title"));
        if (request.getParameter("genre") != null) game.setGenre(request.getParameter("genre"));
        if (request.getParameter("year") != null) game.setReleaseYear(Integer.parseInt(request.getParameter("year")));
        if (request.getParameter("edition") != null) game.setEditionType(request.getParameter("edition"));
        if (request.getParameter("price") != null) game.setPrice(Double.parseDouble(request.getParameter("price")));
        if (request.getParameter("inStock") != null) game.setInStock(Boolean.parseBoolean(request.getParameter("inStock")));

        gameService.update(game);
        response.getWriter().print("{\"message\":\"Игра успешно обновлена\"}");
    }

    // DELETE-запрос: Удалить игру
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        int id = Integer.parseInt(request.getParameter("id"));
        if (purchaseService.hasPurchasesWithGame(id)) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().print("{\"error\":\"Нельзя удалить игру: она есть в покупках\"}");
            return;
        }
        gameService.delete(id);
        response.getWriter().print("{\"message\":\"Игра удалена\"}");
    }

    // Вспомогательный метод для ручного перевода объекта в JSON (без библиотек)
    private String gameToJson(Game g) {
        return String.format(
                "{\"id\":%d,\"title\":\"%s\",\"genre\":\"%s\",\"year\":%d,\"price\":%.2f,\"inStock\":%b}",
                g.getId(), g.getTitle(), g.getGenre(), g.getReleaseYear(), g.getPrice(), g.getInStock()
        );
    }
}