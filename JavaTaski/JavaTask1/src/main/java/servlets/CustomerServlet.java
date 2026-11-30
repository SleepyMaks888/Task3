package servlets;

import models.Customer;
import services.CustomerService;
import services.PurchaseService;
import repositories.jdbc.CustomerRepositoryJdbc;
import repositories.jdbc.PurchaseRepositoryJdbc;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/customers")
public class CustomerServlet extends HttpServlet {
    private final CustomerService customerService = new CustomerService(new CustomerRepositoryJdbc());
    private final PurchaseService purchaseService = new PurchaseService(new PurchaseRepositoryJdbc(), null, null, null);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        String idParam = request.getParameter("id");

        if (idParam == null) {
            List<Customer> customers = customerService.getAll();
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < customers.size(); i++) {
                json.append(customerToJson(customers.get(i)));
                if (i < customers.size() - 1) json.append(",");
            }
            json.append("]");
            response.getWriter().print(json.toString());
        } else {
            Customer customer = customerService.getById(Integer.parseInt(idParam));
            if (customer != null) response.getWriter().print(customerToJson(customer));
            else {
                response.setStatus(404);
                response.getWriter().print("{\"error\":\"Покупатель не найден\"}");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        double balance = Double.parseDouble(request.getParameter("balance"));

        Customer customer = new Customer(name, email, balance);
        customerService.create(customer);
        response.setStatus(201);
        response.getWriter().print("{\"message\":\"Покупатель создан с ID: " + customer.getId() + "\"}");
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

        Customer customer = customerService.getById(Integer.parseInt(idParam));
        if (customer != null) {
            // Гибкое обновление
            if (request.getParameter("name") != null) customer.setName(request.getParameter("name"));
            if (request.getParameter("email") != null) customer.setEmail(request.getParameter("email"));
            if (request.getParameter("balance") != null) customer.setBalance(Double.parseDouble(request.getParameter("balance")));

            customerService.update(customer);
            response.getWriter().print("{\"message\":\"Покупатель обновлен\"}");
        } else {
            response.setStatus(404);
            response.getWriter().print("{\"error\":\"Покупатель не найден\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        int id = Integer.parseInt(request.getParameter("id"));
        if (purchaseService.hasPurchasesByCustomer(id)) {
            response.setStatus(400);
            response.getWriter().print("{\"error\":\"Нельзя удалить покупателя: у него есть покупки\"}");
            return;
        }
        customerService.delete(id);
        response.getWriter().print("{\"message\":\"Покупатель удален\"}");
    }

    private String customerToJson(Customer c) {
        return String.format("{\"id\":%d,\"name\":\"%s\",\"email\":\"%s\",\"balance\":%.2f}",
                c.getId(), c.getName(), c.getEmail(), c.getBalance());
    }
}