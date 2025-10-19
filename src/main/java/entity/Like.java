package entity;

import java.util.UUID;

public class Like {
    private Integer letter;
    private UUID sender;

    public Like() {
    }

    public Like(Integer letter, UUID sender) {
        this.letter = letter;
        this.sender = sender;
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
}