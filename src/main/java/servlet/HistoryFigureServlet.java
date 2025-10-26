package servlet;

import entity.HistoryFigure;
import exception.PathVariableException;
import service.HistoryFigureService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/history-figure/*")
public class HistoryFigureServlet extends HttpServlet {

    private HistoryFigureService historicalFigureService;

    @Override
    public void init() {
        historicalFigureService = (HistoryFigureService) getServletContext().getAttribute("historicalFigureService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        HistoryFigure historyFigure = null;
        try {
            historyFigure = historicalFigureService.getByPath(pathInfo);
        } catch (PathVariableException e) {
            resp.sendError(404);
        }
        req.setAttribute("historyFigure", historyFigure);
        req.getRequestDispatcher("/ftl/history-figure.ftl").forward(req, resp);
    }
}