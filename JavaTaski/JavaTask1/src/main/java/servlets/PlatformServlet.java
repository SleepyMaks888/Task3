package servlets;

import models.Platform;
import services.PlatformService;
import services.PurchaseService;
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

@WebServlet("/platforms")
public class PlatformServlet extends HttpServlet {
    private final PlatformService platformService = new PlatformService(new PlatformRepositoryJdbc());
    private final PurchaseService purchaseService = new PurchaseService(new PurchaseRepositoryJdbc(), null, null, null);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String idParam = request.getParameter("id");

        if (idParam == null) {
            List<Platform> platforms = platformService.getAll();
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < platforms.size(); i++) {
                json.append(platformToJson(platforms.get(i)));
                if (i < platforms.size() - 1) json.append(",");
            }
            json.append("]");
            out.print(json.toString());
        } else {
            Platform platform = platformService.getById(Integer.parseInt(idParam));
            if (platform != null) out.print(platformToJson(platform));
            else {
                response.setStatus(404);
                out.print("{\"error\":\"Платформа не найдена\"}");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        String name = request.getParameter("name");
        String model = request.getParameter("model");
        int year = Integer.parseInt(request.getParameter("year"));

        Platform platform = new Platform(name, model, year);
        platformService.create(platform);
        response.setStatus(201);
        response.getWriter().print("{\"message\":\"Платформа создана с ID: " + platform.getId() + "\"}");
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        String idParam = request.getParameter("id");
        if (idParam == null) {
            response.setStatus(400);
            response.getWriter().print("{\"error\":\"Не передан id\"}");
            return;
        }

        Platform platform = platformService.getById(Integer.parseInt(idParam));
        if (platform != null) {
            // Гибкое обновление: меняем только то, что пришло
            if (request.getParameter("name") != null) platform.setName(request.getParameter("name"));
            if (request.getParameter("model") != null) platform.setModel(request.getParameter("model"));
            if (request.getParameter("year") != null) platform.setReleaseYear(Integer.parseInt(request.getParameter("year")));

            platformService.update(platform);
            response.getWriter().print("{\"message\":\"Платформа обновлена\"}");
        } else {
            response.setStatus(404);
            response.getWriter().print("{\"error\":\"Платформа не найдена\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        int id = Integer.parseInt(request.getParameter("id"));
        if (purchaseService.hasPurchasesWithPlatform(id)) {
            response.setStatus(400);
            response.getWriter().print("{\"error\":\"Нельзя удалить платформу: есть покупки на неё\"}");
            return;
        }
        platformService.delete(id);
        response.getWriter().print("{\"message\":\"Платформа удалена\"}");
    }

    private String platformToJson(Platform p) {
        return String.format("{\"id\":%d,\"name\":\"%s\",\"model\":\"%s\",\"year\":%d}",
                p.getId(), p.getName(), p.getModel(), p.getReleaseYear());
    }
}