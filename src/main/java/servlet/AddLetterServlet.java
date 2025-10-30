package servlet;

import dto.HistoryFigureOptionDto;
import dto.UserViewDto;
import entity.Letter;
import entity.User;
import exception.QueryFailedException;
import repository.HistoryFigureRepository;
import repository.UserRepository;
import service.HistoryFigureService;
import service.LetterService;
import service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@WebServlet("/add")
public class AddLetterServlet extends HttpServlet {

    private HistoryFigureService historyFigureService;
    private UserService userService;
    private LetterService letterService;

    @Override
    public void init() throws ServletException {
        historyFigureService = (HistoryFigureService) getServletContext().getAttribute("historyFigureService");
        userService = (UserService) getServletContext().getAttribute("userService");
        letterService = (LetterService) getServletContext().getAttribute("letterService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<HistoryFigureOptionDto> res = historyFigureService.getAllNames();
        req.setAttribute("historyFigures", res);
        req.getRequestDispatcher("/ftl/add-letter.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int senderId;
        int recipientId;
        int year;
        try {
            senderId = Integer.parseInt(req.getParameter("senderId"));
            recipientId = Integer.parseInt(req.getParameter("recipientId"));
            year = Integer.parseInt(req.getParameter("year"));
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/add");
            return;
        }
        if (senderId == recipientId) {
            resp.sendRedirect(req.getContextPath() + "/add");
            return;
        }
        String title = req.getParameter("title");
        String text = req.getParameter("text");
        String email = (String) req.getSession().getAttribute("email");
        Optional<UserViewDto> optionalUser = userService.findUserByEmail(email);
        if (optionalUser.isPresent()) {
            String userId = optionalUser.get().getUuid();
            try {
                letterService.save(new Letter(senderId, recipientId, userId, title, year, text));
            } catch (QueryFailedException e) {
                resp.sendRedirect(req.getContextPath() + "/add");
                return;
            }
        }
        resp.sendRedirect(req.getContextPath());
    }
}
