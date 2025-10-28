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

@WebServlet("/ajax-filter")
public class FilterServlet extends HttpServlet {

    private LetterService letterService;

    @Override
    public void init() throws ServletException {
        letterService = (LetterService) getServletContext().getAttribute("letterService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String query = req.getParameter("query");
        String sortOrder = req.getParameter("sortOrder");
        System.out.println(query + " "+ sortOrder);
        List<LetterViewDto> filtered = letterService.getAllLetterViewsFilter(query);
        if ("year_asc".equals(sortOrder)) {
            letterService.resultOrderBy(filtered, "year", true);
        } else if ("year_desc".equals(sortOrder)) {
            letterService.resultOrderBy(filtered, "year",false);
        }
        req.setAttribute("letters", filtered);
        req.getRequestDispatcher("/ftl/main-letters-fragment.ftl").forward(req, resp);
    }
}
