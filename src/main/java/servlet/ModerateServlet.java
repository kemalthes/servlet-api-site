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

@WebServlet("/moderate")
public class ModerateServlet extends HttpServlet {

    private LetterService letterService;

    @Override
    public void init() {
        letterService = (LetterService) getServletContext().getAttribute("letterService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int PAGE = 1;
        int PAGE_SIZE = 5;
        List<LetterViewDto> letters = letterService.getAllUncheckedLetterViews(PAGE, PAGE_SIZE);
        System.out.println(letters);
        if (letters != null && !letters.isEmpty()) {
            req.setAttribute("letters", letters);
        }
        req.getRequestDispatcher("/ftl/moderate.ftl").forward(req, resp);
    }
}
