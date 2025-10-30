package servlet;

import dto.CommentViewDto;
import dto.LetterViewDto;
import exception.PathVariableException;
import service.CommentService;
import service.LetterService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name="Letter", urlPatterns = "/letters/*")
public class LetterServlet extends HttpServlet {

    private LetterService letterService;
    private CommentService commentService;

    @Override
    public void init() {
        letterService = (LetterService) getServletContext().getAttribute("letterService");
        commentService = (CommentService) getServletContext().getAttribute("commentService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        LetterViewDto letter;
        List<CommentViewDto> comments;
        try {
            comments = commentService.getByLetterId(pathInfo);
            letter = letterService.getCheckedByPath(pathInfo);
        } catch (PathVariableException e) {
            resp.sendError(404);
            return;
        }
        req.setAttribute("letter", letter);
        req.setAttribute("comments", comments);
        req.getRequestDispatcher("/ftl/letter.ftl").forward(req, resp);
    }
}