package servlet;

import dto.ErrorDto;
import dto.SignUpDto;
import repository.UserRepository;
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

@WebServlet(name = "SignUp", urlPatterns = "/sign-up")
public class SignUpServlet extends HttpServlet {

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
            req.getRequestDispatcher("/ftl/signup.ftl").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        SignUpDto signUpDto = new SignUpDto(
                req.getParameter("email"),
                req.getParameter("password"),
                req.getParameter("name"));
        List<ErrorDto> errors = service.signUp(signUpDto);
        if (!errors.isEmpty()) {
            req.getSession(true).setAttribute("errors", errors);
            req.setAttribute("signUpDto", signUpDto);
            req.getRequestDispatcher("/ftl/signup.ftl").forward(req, resp);
        } else {
            Cookie rememberCookie = new Cookie("remember-me", userService.findUserByEmail(signUpDto.getEmail())
                    .orElseThrow().getUuid());
            rememberCookie.setMaxAge(60 * 60 * 24 * 14);
            rememberCookie.setPath(req.getContextPath());
            rememberCookie.setHttpOnly(true);
            resp.addCookie(rememberCookie);
            req.getSession(true).setAttribute("email", signUpDto.getEmail());
            req.getSession(true).setAttribute("errors", null);
            resp.sendRedirect("%s/profile".formatted(req.getContextPath()));
        }
    }
}
