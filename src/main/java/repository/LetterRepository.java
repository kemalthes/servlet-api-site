package repository;

import dto.LetterViewDto;
import entity.Letter;
import rowmapper.LetterViewDtoRowMapper;
import service.LetterService;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LetterRepository {

    private final DataSource dataSource;

    public LetterRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public boolean save(Letter letter) {
        //language=sql
        String QUERY = "insert into letters (sender, recipient, creator, title, year, text) values (?, ?, cast(? as uuid), ?, ?, ?)";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(QUERY)) {
            ps.setInt(1, letter.getSender());
            ps.setInt(2, letter.getRecipient());
            ps.setString(3, letter.getCreator());
            ps.setString(4, letter.getTitle());
            ps.setInt(5, letter.getYear());
            ps.setString(6, letter.getText());
            return ps.executeUpdate() != 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public LetterViewDto getCheckedById(Integer id, boolean isChecked) {
        //language=sql
        String QUERY = """
                  select l.id, l.title, l.year, l.text, se.name, se.id, re.name, re.id, u.name, u.uuid from letters l
                  join users u on u.uuid = l.creator
                  join history_figures se on se.id = l.sender
                  join history_figures re on re.id = l.recipient
                  where l.id = ? and checked = ?
                  """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(QUERY)) {
            ps.setInt(1, id);
            ps.setBoolean(2, isChecked);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return LetterViewDtoRowMapper.toPojo(rs);
                }
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<LetterViewDto> getAllLetterChecked(int page, int pageSize, boolean isChecked) {
        List<LetterViewDto> letterViews = new ArrayList<>();
        //language=sql
        String QUERY = """
                select l.id, l.title, l.year, l.text, s.name, s.id, r.name, r.id, u.name, u.uuid
                from letters l
                join history_figures s on s.id = l.sender
                join history_figures r on r.id = l.recipient
                join users u on u.uuid = l.creator
                where checked = ?
                offset ? limit ?
                """;
        int offset = (page - 1) * pageSize;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(QUERY)) {
            ps.setBoolean(1, isChecked);
            ps.setInt(2, offset);
            ps.setInt(3, pageSize);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                letterViews.add(LetterViewDtoRowMapper.toPojo(rs));
            }
            return letterViews;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<LetterViewDto> getAllLettersCheckedWhere(String query, int page, int pageSize, boolean isChecked) {
        List<LetterViewDto> letterViews = new ArrayList<>();
        //language=sql
        String QUERY = """
                select l.id, l.title, l.year, l.text, s.name, s.id, r.name, r.id, u.name, u.uuid
                from letters l
                join history_figures s on s.id = l.sender
                join history_figures r on r.id = l.recipient
                join users u on u.uuid = l.creator
                where checked = ? and lower(l.title) like lower(?)
                offset ? limit ?
                """;
        int offset = (page - 1) * pageSize;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(QUERY)) {
            ps.setBoolean(1, isChecked);
            ps.setString(2, "%" + query + "%");
            ps.setInt(3, offset);
            ps.setInt(4, pageSize);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                letterViews.add(LetterViewDtoRowMapper.toPojo(rs));
            }
            return letterViews;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<LetterViewDto> getAllLettersCheckedFilterByYearAscWhere(String query, int page, int pageSize, boolean isChecked) {
        List<LetterViewDto> letterViews = new ArrayList<>();
        //language=sql
        String QUERY = """
                select l.id, l.title, l.year, l.text, s.name, s.id, r.name, r.id, u.name, u.uuid
                from letters l
                join history_figures s on s.id = l.sender
                join history_figures r on r.id = l.recipient
                join users u on u.uuid = l.creator
                where lower(l.title) like lower(?) and checked = ?
                order by l.year
                offset ? limit ?;
                """;
        int offset = (page - 1) * pageSize;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(QUERY)) {
            ps.setString(1, "%" + query + "%");
            ps.setBoolean(2, isChecked);
            ps.setInt(3, offset);
            ps.setInt(4, pageSize);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                letterViews.add(LetterViewDtoRowMapper.toPojo(rs));
            }
            return letterViews;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<LetterViewDto> getAllLettersCheckedFilterByYearDescWhere(String query, int page, int pageSize, boolean isChecked) {
        List<LetterViewDto> letterViews = new ArrayList<>();
        //language=sql
        String QUERY = """
                select l.id, l.title, l.year, l.text, s.name, s.id, r.name, r.id, u.name, u.uuid
                from letters l
                join history_figures s on s.id = l.sender
                join history_figures r on r.id = l.recipient
                join users u on u.uuid = l.creator
                where lower(l.title) like lower(?) and checked = ?
                order by l.year desc
                offset ? limit ?;
                """;
        int offset = (page - 1) * pageSize;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(QUERY)) {
            ps.setString(1, "%" + query + "%");
            ps.setBoolean(2, isChecked);
            ps.setInt(3, offset);
            ps.setInt(4, pageSize);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                letterViews.add(LetterViewDtoRowMapper.toPojo(rs));
            }
            return letterViews;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<LetterViewDto> getAllLetterViewCheckedWhereHistoryFigureIdIs(int id) {
        List<LetterViewDto> letterViews = new ArrayList<>();
        //language=sql
        String QUERY = """
                select l.id, l.title, l.year, l.text, s.name, s.id, r.name, r.id, u.name, u.uuid
                from letters l
                join history_figures s on s.id = l.sender
                join history_figures r on r.id = l.recipient
                join users u on u.uuid = l.creator
                where checked = true and (s.id = ? or r.id = ?);
                """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(QUERY)) {
            preparedStatement.setInt(1, id);
            preparedStatement.setInt(2, id);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                letterViews.add(LetterViewDtoRowMapper.toPojo(rs));
            }
            return letterViews;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean updateLetterToChecked(Letter letter) {
        // language=sql
        String QUERY = """
                update letters set
                sender = ?,
                recipient = ?,
                creator = cast (? as uuid),
                title = ?,
                year = ?,
                text = ?,
                checked = true
                where id = cast (? as integer)
                """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(QUERY)) {

            ps.setInt(1, letter.getSender());
            ps.setInt(2, letter.getRecipient());
            ps.setString(3, letter.getCreator());
            ps.setString(4, letter.getTitle());
            ps.setInt(5, letter.getYear());
            ps.setString(6, letter.getText());
            ps.setInt(7, letter.getId());
            return ps.executeUpdate() != 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteById(int letterId) {
        String sql = "delete from letters where id = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, letterId);
            return ps.executeUpdate() != 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
