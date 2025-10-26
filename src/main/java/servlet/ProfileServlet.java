package servlet;

import dto.ErrorDto;
import dto.SignInDto;
import dto.UserViewDto;
import entity.User;
import service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Optional;
import java.util.UUID;


@WebServlet("/profile/*")
public class ProfileServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() {
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        HttpSession session = req.getSession();
        String email = (String) session.getAttribute("email");
        Optional<UserViewDto> optionalCurrentUser = userService.findUserByEmail(email);
        boolean isOwnProfile = false;
        if (pathInfo == null || pathInfo.equals("/")) {
            if (optionalCurrentUser.isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/sign-in");
                return;
            }
            resp.sendRedirect(req.getContextPath() + "/profile/" + optionalCurrentUser.get().getUuid());
            return;
        }
        String uuid = pathInfo.substring(1);
        if (!isValidUUID(uuid)) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        Optional<UserViewDto> profileUser= userService.findUserById(uuid);
        if (profileUser.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        if (optionalCurrentUser.isPresent()) {
            isOwnProfile = optionalCurrentUser.get().getUuid().equals(profileUser.get().getUuid());
        }
        req.setAttribute("user", profileUser.orElse(null));
        req.setAttribute("isOwnProfile", isOwnProfile);
        req.getRequestDispatcher("/ftl/profile.ftl").forward(req, resp);
    }

    private boolean isValidUUID(String uuid) {
        try {
            UUID.fromString(uuid);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
