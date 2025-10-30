package filter;

import dto.UserViewDto;
import service.UserService;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class AdminPanelFilter extends HttpFilter {
    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpSession session = req.getSession(false);
        String userRole = null;
        if (session != null && session.getAttribute("email") != null) {
            UserViewDto user = userService.findUserByEmail((String) session.getAttribute("email")).orElse(null);
            if (user != null) {
                userRole = user.getRole();
            }
        }
        req.setAttribute("userRole", userRole);
        chain.doFilter(req, res);
    }
}
