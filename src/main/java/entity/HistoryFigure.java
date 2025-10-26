package entity;

public class HistoryFigure {

    private Integer id;
    private String name;
    private Integer born;
    private Integer died;
    private String description;
    private String avatarUrl;

    public HistoryFigure() {}

    public HistoryFigure(Integer id, String name, Integer born, Integer died, String description, String avatarUrl) {
        this.id = id;
        this.name = name;
        this.born = born;
        this.died = died;
        this.description = description;
        this.avatarUrl = avatarUrl;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getBorn() {
        return born;
    }

    public void setBorn(Integer born) {
        this.born = born;
    }

    public Integer getDied() {
        return died;
    }

    public void setDied(Integer died) {
        this.died = died;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }
}

