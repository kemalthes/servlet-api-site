package entity;

import java.util.UUID;

public class Comment {

    private Integer id;
    private Integer letter;
    private UUID sender;
    private String text;

    public Comment() {
    }

    public Comment(Integer id, Integer letter, UUID sender, String text) {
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

    public UUID getSender() {
        return sender;
    }

    public void setSender(UUID sender) {
        this.sender = sender;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
