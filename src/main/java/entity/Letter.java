package entity;

public class Letter {
    private Integer id;
    private Integer sender;
    private Integer recipient;
    private String creator;
    private String title;
    private Integer year;
    private String text;

    public Letter(Integer sender, Integer recipient, String creator, String title, String year, String text) {
    }

    public Letter(Integer id, Integer sender, Integer recipient, String creator, String title, Integer year, String text) {
        this.id = id;
        this.sender = sender;
        this.recipient = recipient;
        this.creator = creator;
        this.title = title;
        this.year = year;
        this.text = text;
    }

    public Letter(Integer sender, Integer recipient, String creator, String title, Integer year, String text) {
        this.sender = sender;
        this.recipient = recipient;
        this.creator = creator;
        this.title = title;
        this.year = year;
        this.text = text;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getSender() {
        return sender;
    }

    public void setSender(Integer sender) {
        this.sender = sender;
    }

    public Integer getRecipient() {
        return recipient;
    }

    public void setRecipient(Integer recipient) {
        this.recipient = recipient;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}