package repository;

import dto.LetterViewDto;
import entity.HistoryFigure;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HistoryFigureRepository {

    private final DataSource dataSource;

    public HistoryFigureRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public HistoryFigure getById(Integer id) {
        //language=sql
        String QUERY = """
                  select h.name, h.born, h.died, h.description, h.avatarurl from history_figures h
                  where h.id = ?
                  """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(QUERY)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return new HistoryFigure(id,
                            rs.getString(1),
                            rs.getInt(2),
                            rs.getInt(3),
                            rs.getString(4),
                            rs.getString(5));
                }
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
