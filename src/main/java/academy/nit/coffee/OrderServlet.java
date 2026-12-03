package academy.nit.coffee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            String drink = request.getParameter("drink");
            int quantity = Integer.parseInt(
                request.getParameter("quantity")
            );

            int total = CoffeeOrder.totalCents(drink, quantity);

            response.setStatus(HttpServletResponse.SC_OK);

            response.getWriter().write(
                "{\"drink\":\"" + drink +
                "\",\"quantity\":" + quantity +
                ",\"totalCents\":" + total +
                ",\"message\":\"Demo order placed (no payment charged)\"}"
            );

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(
                "{\"error\":\"Invalid coffee order\"}"
            );
        }
    }
}
