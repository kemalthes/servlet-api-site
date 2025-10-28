package rowmapper;

import dto.LetterViewDto;

import java.sql.ResultSet;
import java.sql.SQLException;

public class LetterViewDtoRowMapper {

    private LetterViewDtoRowMapper() {}

    public static LetterViewDto toPojo(ResultSet rs) throws SQLException {
        return new LetterViewDto(rs.getInt(1),
                rs.getString(2),
                rs.getString(3),
                rs.getString(4),
                rs.getString(5),
                rs.getInt(6),
                rs.getString(7),
                rs.getInt(8),
                rs.getString(9),
                rs.getString(10));
    }
}
