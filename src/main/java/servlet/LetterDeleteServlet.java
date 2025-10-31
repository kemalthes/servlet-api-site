package servlet;

import exception.QueryFailedException;
import service.LetterService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ajax-letter-delete")
public class LetterDeleteServlet extends HttpServlet {

    private LetterService letterService;

    @Override
    public void init() throws ServletException {
        letterService = (LetterService) getServletContext().getAttribute("letterService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing letter id");
            return;
        }
        int letterId;
        try {
            letterId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid letter id");
            return;
        }
        try {
            letterService.deleteById(letterId);
            resp.setStatus(HttpServletResponse.SC_OK);
        } catch (QueryFailedException e) {
            resp.sendError(404);
        }
    }
}
