package repository;

import dto.HistoryFigureOptionDto;
import dto.LetterViewDto;
import entity.HistoryFigure;
import rowmapper.LetterViewDtoRowMapper;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

    public List<HistoryFigureOptionDto> getAll() {
        List<HistoryFigureOptionDto> historyFigureOptionDtos = new ArrayList<>();
        //language=sql
        String QUERY = """
                select id, name from history_figures;
                """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(QUERY)) {
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                historyFigureOptionDtos.add(new HistoryFigureOptionDto(
                        rs.getInt(1),
                        rs.getString(2)));
            }
            return historyFigureOptionDtos;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
