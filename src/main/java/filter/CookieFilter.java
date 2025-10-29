package filter;

import dto.UserViewDto;
import service.UserService;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Optional;

public class CookieFilter extends HttpFilter {

    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws IOException, ServletException {
        Cookie[] cookies = req.getCookies();
        Optional<UserViewDto> optionalUser;
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("remember-me".equals(c.getName())) {
                    String uuid = c.getValue();
                    if (uuid != null && !uuid.isEmpty()) {
                        optionalUser = userService.findUserById(uuid);
                        if (optionalUser.isPresent()) {
                            HttpSession session = req.getSession();
                            if (session.getAttribute("email") == null) {
                                session.setAttribute("email", optionalUser.get().getEmail());
                            }
                            break;
                        }
                    }
                }
            }
        }
        chain.doFilter(req, res);
    }
}
