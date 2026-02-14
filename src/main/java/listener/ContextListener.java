package listener;

import com.cloudinary.Cloudinary;
import com.zaxxer.hikari.HikariDataSource;
import repository.CommentRepository;
import repository.HistoryFigureRepository;
import repository.LetterRepository;
import repository.UserRepository;
import service.AuthorizationService;
import service.CommentService;
import service.HistoryFigureService;
import service.LetterService;
import service.UserService;
import service.ValidationService;
import util.CloudinaryFactory;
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
                System.getenv("K_DB_URL"),
                System.getenv("K_DB_USER"),
                System.getenv("K_DB_PASSWORD")
        );
        Cloudinary cloudinary = CloudinaryFactory.getInstance(
                System.getenv("CLOUD_NAME"),
                System.getenv("API_KEY"),
                System.getenv("API_SECRET")
        );
        LetterRepository letterRepository = new LetterRepository(dataSource);
        CommentRepository commentRepository = new CommentRepository(dataSource);
        UserRepository userRepository = new UserRepository(dataSource);
        HistoryFigureRepository historyFigureRepository = new HistoryFigureRepository(dataSource);
        LetterService letterService = new LetterService(letterRepository);
        CommentService commentService = new CommentService(commentRepository);
        ValidationService validationService = new ValidationService();
        AuthorizationService authorizationService = new AuthorizationService(validationService, userRepository);
        UserService userService = new UserService(userRepository, validationService, cloudinary);
        HistoryFigureService historyFigureService = new HistoryFigureService(historyFigureRepository);
        servletContext.setAttribute("dataSource", dataSource);
        servletContext.setAttribute("letterService", letterService);
        servletContext.setAttribute("commentService", commentService);
        servletContext.setAttribute("authService", authorizationService);
        servletContext.setAttribute("userService", userService);
        servletContext.setAttribute("historyFigureService", historyFigureService);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        HikariDataSource dataSource = (HikariDataSource) sce.getServletContext().getAttribute("dataSource");
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
