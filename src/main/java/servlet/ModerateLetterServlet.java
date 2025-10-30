package servlet;

import dto.HistoryFigureOptionDto;
import dto.LetterViewDto;
import dto.UserViewDto;
import entity.HistoryFigure;
import entity.Letter;
import entity.User;
import exception.PathVariableException;
import exception.QueryFailedException;
import service.HistoryFigureService;
import service.LetterService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/moderate/*")
public class ModerateLetterServlet extends HttpServlet {

    private LetterService letterService;
    private HistoryFigureService historyFigureService;

    @Override
    public void init() {
        letterService = (LetterService) getServletContext().getAttribute("letterService");
        historyFigureService = (HistoryFigureService) getServletContext().getAttribute("historyFigureService");

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        LetterViewDto letter;
        try {
            letter = letterService.getUncheckedByPath(pathInfo);
        } catch (PathVariableException e) {
            resp.sendError(404);
            return;
        }
        req.setAttribute("letter", letter);
        List<HistoryFigureOptionDto> res = historyFigureService.getAllNames();
        req.setAttribute("historyFigures", res);
        req.getRequestDispatcher("/ftl/moderate-letter.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        int senderId;
        int recipientId;
        int year;
        try {
            senderId = Integer.parseInt(req.getParameter("senderId"));
            recipientId = Integer.parseInt(req.getParameter("recipientId"));
            year = Integer.parseInt(req.getParameter("year"));
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/moderate");
            return;
        }
        if (senderId == recipientId) {
            resp.sendRedirect(req.getContextPath() + "/moderate");
            return;
        }
        String title = req.getParameter("title");
        String text = req.getParameter("text");
        String email = (String) req.getSession().getAttribute("email");
        String creator = null;
        if (letterService.getUncheckedByPath(pathInfo) != null) {
            creator = letterService.getUncheckedByPath(pathInfo).userUuid();
        } else {
            resp.sendError(404);
        }
        Letter letter = new Letter(senderId, recipientId, creator, title, year, text);
        try {
            letterService.updateLetterToChecked(pathInfo, letter);
        } catch (QueryFailedException e) {
            resp.sendRedirect(req.getContextPath());
            return;
        } catch (PathVariableException e) {
            resp.sendError(404);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/moderate");
    }
}
