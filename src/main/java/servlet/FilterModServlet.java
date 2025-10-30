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

@WebServlet("/ajax-filter-mod")
public class FilterModServlet extends HttpServlet {

    private LetterService letterService;

    @Override
    public void init() throws ServletException {
        letterService = (LetterService) getServletContext().getAttribute("letterService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String query = req.getParameter("query");
        String sortOrder = req.getParameter("sortOrder");
        boolean asc = true;
        String filterProperty = "";
        if ("year_asc".equals(sortOrder)) {
            filterProperty = "year";
        } else if ("year_desc".equals(sortOrder)) {
            asc = false;
            filterProperty = "year";
        }
        int page = 1;
        int pageSize = 5;
        String pageParam = req.getParameter("page");
        if (pageParam != null) {
            try {
                page = Integer.parseInt(pageParam);
                if (page < 1) page = 1;
            } catch (NumberFormatException ignored) {}
        }
        List<LetterViewDto> letters = letterService.getAllUncheckedLetterViewsFilter(query, filterProperty, asc, page, pageSize);
        req.setAttribute("letters", letters);
        req.getRequestDispatcher("/ftl/main-letters-mod-fragment.ftl").forward(req, resp);
    }
}
