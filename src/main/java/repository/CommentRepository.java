package repository;

import dto.CommentViewDto;
import entity.Comment;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CommentRepository {

    private final DataSource dataSource;

    public CommentRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<CommentViewDto> getCommentsByLetterId(Integer id, int page, int pageSize) {
        List<CommentViewDto> comments = new ArrayList<>();
        String QUERY = """
            select c.id, u.name, u.uuid, c.text
            from comments c
            join users u on c.sender = u.uuid
            where c.letter = ?
            order by c.created_at desc
            limit ? offset ?
            """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(QUERY)) {
            preparedStatement.setInt(1, id);
            preparedStatement.setInt(2, pageSize); // лимит
            preparedStatement.setInt(3, (page - 1) * pageSize); // offset
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                comments.add(new CommentViewDto(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4)
                ));
            }
            return comments;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Integer save(Comment comment) {
        String sql = "insert into comments (letter, sender, text) values (?, cast (? as uuid), ?) returning id";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, comment.getLetter());
            ps.setString(2, comment.getSender());
            ps.setString(3, comment.getText());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении комментария", e);
        }
    }

    public boolean delete(Integer id) {
        //language=sql
        String QUERY = "DELETE FROM comments WHERE id = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(QUERY)) {
            ps.setInt(1, id);
            return ps.executeUpdate() != 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<Comment> findById(Integer commentId) {
        String query = "select id, letter, sender, text from comments where id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, commentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Comment comment = new Comment();
                    comment.setId(rs.getInt("id"));
                    comment.setLetter(rs.getInt("letter"));
                    comment.setSender(rs.getString("sender"));
                    comment.setText(rs.getString("text"));
                    return Optional.of(comment);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }
}
