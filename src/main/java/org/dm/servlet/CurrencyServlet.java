package org.dm.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.dm.dao.CurrencyDao;
import org.dm.service.CurrencyService;
import org.dm.util.JsonResponseWriter;

import java.io.IOException;

@WebServlet("/currencies")
public class CurrencyServlet extends HttpServlet {

    private final CurrencyService service = new CurrencyService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        JsonResponseWriter.write(resp,HttpServletResponse.SC_OK,service.findAll());

    }
}
