package entity;

public class Comment {

    private Integer id;
    private Integer letter;
    private String sender;
    private String text;

    public Comment() {
    }

    public Comment(Integer letter, String sender, String text) {
        this.letter = letter;
        this.sender = sender;
        this.text = text;
    }

    public Comment(Integer id, Integer letter, String sender, String text) {
        this.id = id;
        this.letter = letter;
        this.sender = sender;
        this.text = text;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getLetter() {
        return letter;
    }

    public void setLetter(Integer letter) {
        this.letter = letter;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
