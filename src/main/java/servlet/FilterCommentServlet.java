package servlet;

import dto.CommentViewDto;
import dto.UserViewDto;
import service.CommentService;
import service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/ajax-comments")
public class FilterCommentServlet extends HttpServlet {

    private CommentService commentService;
    private UserService userService;

    @Override
    public void init() throws ServletException {
        commentService = (CommentService) getServletContext().getAttribute("commentService");
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String letterIdParam = req.getParameter("letterId");
        if (letterIdParam == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing letterId parameter");
            return;
        }
        int page = 1;
        int pageSize = 10;
        try {
            String pageParam = req.getParameter("page");
            if (pageParam != null) {
                page = Integer.parseInt(pageParam);
                if (page < 1) page = 1;
            }
        } catch (NumberFormatException ignored) {}
        List<CommentViewDto> comments = commentService.getByLetterId("/" + letterIdParam, page, pageSize);
        String email = (String) req.getSession().getAttribute("email");
        String currentUserUuid = userService.findUserByEmail(email).map(UserViewDto::getUuid).orElse(null);
        req.setAttribute("currentUserUuid", currentUserUuid);
        req.setAttribute("comments", comments);
        req.getRequestDispatcher("/ftl/comments-fragment.ftl").forward(req, resp);
    }
}