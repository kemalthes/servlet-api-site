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
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class AuthorizationFilter extends HttpFilter {

    private UserService userService;
    private static final Map<String, List<String>> accessRules = Map.of(
            "/add", List.of("moderator", "user"),
            "/moderate", List.of("moderator")
    );

    @Override
    public void init() throws ServletException {
        userService = (UserService) getServletContext().getAttribute("userService");
    }

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws IOException, ServletException {
        String path = req.getRequestURI().substring(req.getContextPath().length());
        if (!(path.equals("/add") || path.startsWith("/moderate"))) {
            chain.doFilter(req, res);
            return;
        }
        HttpSession session = req.getSession();
        Optional<UserViewDto> optionalUser = userService.findUserByEmail((String) (session != null ? session.getAttribute("email") : null));
        if (optionalUser.isPresent()) {
            UserViewDto user = optionalUser.get();
            for (var entry : accessRules.entrySet()) {
                String restrictedUrl = entry.getKey();
                List<String> allowedRoles = entry.getValue();
                if (path.startsWith(restrictedUrl)) {
                    if (allowedRoles.contains(user.getRole())) {
                        chain.doFilter(req, res);
                    } else {
                        res.sendRedirect(req.getContextPath() + "/sign-up");
                    }
                    return;
                }
            }
        }
        res.sendRedirect(req.getContextPath() + "/sign-up");
    }
}
