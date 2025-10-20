package listener;

import com.zaxxer.hikari.HikariDataSource;
import repository.CommentRepository;
import repository.LetterRepository;
import service.CommentService;
import service.LetterService;
import util.HikariFactory;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class ContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        HikariDataSource dataSource = HikariFactory.create(
                "jdbc:postgresql://localhost:5432/oris_semester_work_db",
                    "postgres",
                "root"
        );
        LetterRepository letterRepository = new LetterRepository(dataSource);
        CommentRepository commentRepository = new CommentRepository(dataSource);
        LetterService letterService = new LetterService(letterRepository);
        CommentService commentService = new CommentService(commentRepository);
        sce.getServletContext().setAttribute("dataSource", dataSource);
        sce.getServletContext().setAttribute("letterService", letterService);
        sce.getServletContext().setAttribute("commentService", commentService);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        HikariDataSource dataSource = (HikariDataSource) sce.getServletContext().getAttribute("dataSource");
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
