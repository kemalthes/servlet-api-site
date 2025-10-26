package servlet;

import dto.UserViewDto;
import service.UserService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Optional;

@WebServlet("/profile/delete/*")
public class ProfileDeleteServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() {
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String pathInfo = req.getPathInfo();
        HttpSession session = req.getSession(false);
        String email = (String) session.getAttribute("email");
        Optional<UserViewDto> optionalCurrentUser = userService.findUserByEmail(email);
        if (optionalCurrentUser.isPresent()) {
            String uuid = null;
            if (pathInfo != null) {
                String[] parts = pathInfo.split("/");
                if (parts.length >= 2) {
                    uuid = parts[1];
                }
            }
            if (!optionalCurrentUser.get().getUuid().equals(uuid)) {
                resp.sendRedirect(req.getContextPath() + "/profile/" + uuid);
                return;
            }
            if (!userService.deleteUser(uuid)) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }
            Cookie cookie = new Cookie("remember-me", "");
            cookie.setMaxAge(0);
            cookie.setPath(req.getContextPath());
            resp.addCookie(cookie);
            session.removeAttribute("email");
            resp.sendRedirect(req.getContextPath());
        } else {
            resp.sendRedirect(req.getContextPath() + "/sign-in");
        }
    }
}
