package listener;

import com.zaxxer.hikari.HikariDataSource;
import repository.CommentRepository;
import repository.LetterRepository;
import repository.UserRepository;
import service.AuthorizationService;
import service.CommentService;
import service.LetterService;
import service.ValidationService;
import util.HikariFactory;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class ContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext servletContext = sce.getServletContext();
        HikariDataSource dataSource = HikariFactory.create(
                "jdbc:postgresql://localhost:5432/oris_semester_work_db",
                    "postgres",
                "root"
        );
        LetterRepository letterRepository = new LetterRepository(dataSource);
        CommentRepository commentRepository = new CommentRepository(dataSource);
        UserRepository userRepository = new UserRepository(dataSource);
        LetterService letterService = new LetterService(letterRepository);
        CommentService commentService = new CommentService(commentRepository);
        ValidationService validationService = new ValidationService();
        AuthorizationService authorizationService = new AuthorizationService(validationService, userRepository);
        servletContext.setAttribute("dataSource", dataSource);
        servletContext.setAttribute("letterService", letterService);
        servletContext.setAttribute("commentService", commentService);
        servletContext.setAttribute("authService", authorizationService);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        HikariDataSource dataSource = (HikariDataSource) sce.getServletContext().getAttribute("dataSource");
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
