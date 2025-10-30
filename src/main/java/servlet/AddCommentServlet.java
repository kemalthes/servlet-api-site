package servlet;

import dto.CommentViewDto;
import dto.UserViewDto;
import entity.Comment;
import exception.QueryFailedException;
import service.CommentService;
import service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/comments/add")
public class AddCommentServlet extends HttpServlet {

    private CommentService commentService;
    private UserService userService;

    @Override
    public void init() throws ServletException {
        commentService = (CommentService) getServletContext().getAttribute("commentService");
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String text = req.getParameter("text");
        String senderUuid = req.getParameter("senderUuid");
        Integer letterId = Integer.parseInt(req.getParameter("letterId"));
        Comment comment = new Comment(letterId, senderUuid, text);
        int id;
        try {
            id = commentService.save(comment);
        } catch (QueryFailedException e) {
            resp.sendError(403);
            return;
        }
        CommentViewDto commentViewDto = new CommentViewDto(
                id,
                userService.findUserById(senderUuid)
                        .map(UserViewDto::getName)
                        .orElse("Unknown"),
                senderUuid,
                text
        );
        req.setAttribute("comment", commentViewDto);
        String email = (String) req.getSession().getAttribute("email");
        String currentUserUuid = userService.findUserByEmail(email).map(UserViewDto::getUuid).orElse(null);
        req.setAttribute("currentUserUuid", currentUserUuid);
        req.getRequestDispatcher("/ftl/comment-fragment.ftl").forward(req, resp);
    }
}
