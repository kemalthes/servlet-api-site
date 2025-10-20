package servlet;


import dto.LetterViewDto;
import service.LetterService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "Main", urlPatterns = "")
public class MainServlet extends HttpServlet {

    private LetterService letterService;

    @Override
    public void init() throws ServletException {
        letterService = (LetterService) getServletContext().getAttribute("letterService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<LetterViewDto> letters = letterService.getAllLetterViews();
        if (letters != null && !letters.isEmpty()) {
            req.setAttribute("letters", letters);
        }
        req.getRequestDispatcher("/main.ftl").forward(req, resp);
    }
}
