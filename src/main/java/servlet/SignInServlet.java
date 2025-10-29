package servlet;

import dto.ErrorDto;
import dto.SignInDto;
import service.AuthorizationService;
import service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "SignIn", urlPatterns = "/sign-in")
public class SignInServlet extends HttpServlet {

    private AuthorizationService service;
    private UserService userService;

    @Override
    public void init() {
        service = (AuthorizationService) getServletContext().getAttribute("authService");
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getSession().getAttribute("email") != null) {
            resp.sendRedirect("%s/profile".formatted(req.getContextPath()));
        } else {
            Object errors = req.getSession().getAttribute("errors");
            if (errors != null) {
                req.setAttribute("errors", errors);
            } else {
                req.setAttribute("errors", null);
            }
            req.getRequestDispatcher("/ftl/signin.ftl").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        SignInDto signInDto = new SignInDto(
                req.getParameter("email"),
                req.getParameter("password"));
        List<ErrorDto> errors = service.signIn(signInDto);
        if (!errors.isEmpty()) {
            req.getSession(true).setAttribute("errors", errors);
            req.setAttribute("signInDto", signInDto);
            req.getRequestDispatcher("/ftl/signin.ftl").forward(req, resp);
        } else {
            Cookie rememberCookie = new Cookie("remember-me", userService.findUserByEmail(signInDto.getEmail())
                    .orElseThrow().getUuid());
            rememberCookie.setMaxAge(60 * 60 * 24 * 14);
            rememberCookie.setPath(req.getContextPath());
            rememberCookie.setHttpOnly(true);
            resp.addCookie(rememberCookie);
            req.getSession(true).setAttribute("email", signInDto.getEmail());
            req.getSession(true).setAttribute("errors", null);
            resp.sendRedirect("%s/profile".formatted(req.getContextPath()));
        }
    }
}
