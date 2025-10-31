package servlet;

import dto.CommentViewDto;
import dto.LetterViewDto;
import dto.UserViewDto;
import entity.User;
import exception.PathVariableException;
import service.CommentService;
import service.LetterService;
import service.UserService;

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
    private UserService userService;

    @Override
    public void init() {
        letterService = (LetterService) getServletContext().getAttribute("letterService");
        commentService = (CommentService) getServletContext().getAttribute("commentService");
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        LetterViewDto letter;
        List<CommentViewDto> comments;
        int PAGE = 1;
        int PAGE_SIZE = 6;
        try {
            comments = commentService.getByLetterId(pathInfo, PAGE, PAGE_SIZE);
            letter = letterService.getCheckedByPath(pathInfo);
        } catch (PathVariableException e) {
            resp.sendError(404);
            return;
        }
        if (pathInfo == null || pathInfo.length() <= 1) {
            resp.sendError(404);
            return;
        }
        req.setAttribute("letter", letter);
        req.setAttribute("comments", comments);
        String email = (String) req.getSession().getAttribute("email");
        String currentUserUuid = userService.findUserByEmail(email).map(UserViewDto::getUuid).orElse(null);
        req.setAttribute("currentUserUuid", currentUserUuid);
        req.getRequestDispatcher("/ftl/letter.ftl").forward(req, resp);
    }
}
