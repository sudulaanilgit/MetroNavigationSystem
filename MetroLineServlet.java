package com.metro.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.metro.dao.MetroLineDAO;
import com.metro.model.MetroLine;

@WebServlet("/metroLines")
public class MetroLineServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        MetroLineDAO dao = new MetroLineDAO();

        List<MetroLine> lines = dao.getAllMetroLines();

        Gson gson = new Gson();

        String json = gson.toJson(lines);

        response.getWriter().write(json);
    }
}
