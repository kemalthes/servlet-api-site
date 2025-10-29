package servlet;

import dto.LetterViewDto;
import entity.HistoryFigure;
import exception.PathVariableException;
import service.HistoryFigureService;
import service.LetterService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/history-figure/*")
public class HistoryFigureServlet extends HttpServlet {

    private HistoryFigureService historicalFigureService;
    private LetterService letterService;

    @Override
    public void init() {
        historicalFigureService = (HistoryFigureService) getServletContext().getAttribute("historyFigureService");
        letterService = (LetterService) getServletContext().getAttribute("letterService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        HistoryFigure historyFigure;
        try {
            historyFigure = historicalFigureService.getByPath(pathInfo);
        } catch (PathVariableException e) {
            resp.sendError(404);
            return;
        }
        List<LetterViewDto> letters = letterService.getAllLetterViewCheckedWhereHistoryFigureIs(historyFigure);
        if (letters != null && !letters.isEmpty()) {
            req.setAttribute("letters", letters);
        }
        req.setAttribute("historyFigure", historyFigure);
        req.getRequestDispatcher("/ftl/history-figure.ftl").forward(req, resp);
    }
}