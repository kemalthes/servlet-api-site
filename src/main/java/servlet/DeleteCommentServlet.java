package servlet;

import dto.UserViewDto;
import service.CommentService;
import service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/comments/delete")
public class DeleteCommentServlet extends HttpServlet {

    private CommentService commentService;
    private UserService userService;

    @Override
    public void init() throws ServletException {
        commentService = (CommentService) getServletContext().getAttribute("commentService");
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer commentId = Integer.valueOf(req.getParameter("id"));
        String email = (String) req.getSession().getAttribute("email");
        UserViewDto user = userService.findUserByEmail(email).orElse(null);
        if (user == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        boolean success = commentService.deleteCommentByIdAndUserUuid(commentId, user);
        if (success) {
            resp.setStatus(HttpServletResponse.SC_OK);
        } else {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
        }
    }
}

