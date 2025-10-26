package servlet;

import com.zaxxer.hikari.HikariDataSource;
import dto.ErrorDto;
import dto.UserViewDto;
import entity.User;
import repository.UserRepository;
import service.UserService;
import util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@WebServlet("/profile/edit/*")
public class ProfileEditServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() {
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    /*@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        HttpSession session = req.getSession(false);
        String email = (String) session.getAttribute("email");
        Optional<UserViewDto> optionalCurrentUser = userService.findUserByEmail(email);
        if (optionalCurrentUser.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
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
        req.setAttribute("user", optionalCurrentUser.get());
        req.setAttribute("errors", null);
        req.getRequestDispatcher("/ftl/profile.ftl").forward(req, resp);
    }*/

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String pathInfo = req.getPathInfo();
        HttpSession session = req.getSession(false);
        String email = (String) session.getAttribute("email");
        Optional<UserViewDto> optionalCurrentUser = userService.findUserByEmail(email);
        if (optionalCurrentUser.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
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
        String name = req.getParameter("name");
        String oldPass = req.getParameter("oldPassword");
        String newPass = req.getParameter("newPassword");
        if (name != null && !name.isBlank()) {
            userService.updateName(optionalCurrentUser.get().getUuid(),name);
            resp.sendRedirect(req.getContextPath() + "/profile/" + optionalCurrentUser.get().getUuid());
            return;
        }
        if (oldPass != null && newPass != null) {
            System.out.println(oldPass + " " + newPass);
            List<ErrorDto> errors = userService.changePassword(uuid, oldPass, newPass);
            if (!errors.isEmpty()) {
                req.getSession(true).setAttribute("errors", errors);

            } else {
                req.getSession(true).setAttribute("errors", null);
            }
            resp.sendRedirect(req.getContextPath() + "/profile/" + optionalCurrentUser.get().getUuid());
        }
    }
}