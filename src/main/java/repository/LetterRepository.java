package repository;

import dto.LetterViewDto;
import entity.Letter;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LetterRepository {

    private final DataSource dataSource;

    public LetterRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<LetterViewDto> getAllLetterView() {
        List<LetterViewDto> letterViews = new ArrayList<>();
        //language=sql
        String QUERY = """
                select l.id, l.title, l.year, l.text, s.name, s.id, r.name, r.id, u.name, u.uuid
                from letters l
                join history_figures s on s.id = l.sender
                join history_figures r on r.id = l.recipient
                join users u on u.uuid = l.creator
                """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(QUERY)) {
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                letterViews.add(new LetterViewDto(rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getInt(6),
                        rs.getString(7),
                        rs.getInt(8),
                        rs.getString(9),
                        rs.getString(10)));
            }
            return letterViews;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Integer save(Letter letter) {
        //language=sql
        String QUERY = "insert into letters (sender, recipient, creator, title, year, text) values (?, ?, ?, ?, ?, ?)";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(QUERY, Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1, letter.getSender());
            ps.setInt(2, letter.getRecipient());
            ps.setString(3, letter.getCreator());
            ps.setString(4, letter.getTitle());
            ps.setInt(5, letter.getYear());
            ps.setString(6, letter.getText());
            if (ps.executeUpdate() != 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public LetterViewDto getById(Integer id) {
        //language=sql
        String QUERY = """
                  select l.title, l.year, l.text, se.name, se.id, re.name, re.id, u.name, u.uuid from letters l
                  join users u on u.uuid = l.creator
                  join history_figures se on se.id = l.sender
                  join history_figures re on re.id = l.recipient
                  where l.id = ?
                  """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(QUERY)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return new LetterViewDto(id,
                            rs.getString(1),
                            rs.getString(2),
                            rs.getString(3),
                            rs.getString(4),
                            rs.getInt(5),
                            rs.getString(6),
                            rs.getInt(7),
                            rs.getString(8),
                            rs.getString(9));
                }
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean update(Letter letter) {
        //language=sql
        String QUERY = """
            update letters
            set sender = ?,
                   recipient = ?,
                   creator = ?,
                   title = ?,
                   year = ?,
                   text = ?
            where id = ?
            """;
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(QUERY);
            preparedStatement.setInt(1, letter.getSender());
            preparedStatement.setInt(2, letter.getRecipient());
            preparedStatement.setString(3, letter.getCreator());
            preparedStatement.setString(4, letter.getTitle());
            preparedStatement.setInt(5, letter.getYear());
            preparedStatement.setString(6, letter.getText());
            preparedStatement.setInt(7, letter.getId());
            return preparedStatement.executeUpdate() != 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteById(Integer id) {
        //language=sql
        String QUERY = "delete from letters where id = ?";
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(QUERY);
            statement.setInt(1, id);
            return statement.executeUpdate() != 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
