package repository;

import dto.CommentViewDto;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CommentRepository {

    private final DataSource dataSource;

    public CommentRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<CommentViewDto> getCommentsById(Integer id) {
        List<CommentViewDto> comments = new ArrayList<>();
        //language=sql
        String QUERY = """
                select c.id, u.name, c.text
                from comments c
                join users u on c.sender = u.uuid
                where c.letter = ?
                """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(QUERY)) {
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                comments.add(new CommentViewDto(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3)
                ));
            }
            return comments;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
