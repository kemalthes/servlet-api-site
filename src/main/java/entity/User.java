package entity;

import java.util.UUID;

public class User {

    private UUID uuid;
    private String name;
    private String email;
    private String role;
    private String avatarId;
    private Integer avatarVersion;

    public User() {}

    public User(UUID uuid, String name, String email, String role, String avatarId, Integer avatarVersion) {
        this.uuid = uuid;
        this.name = name;
        this.email = email;
        this.role = role;
        this.avatarId = avatarId;
        this.avatarVersion = avatarVersion;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;

    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getAvatarId() {
        return avatarId;
    }

    public void setAvatarId(String avatarId) {
        this.avatarId = avatarId;
    }

    public Integer getAvatarVersion() {
        return avatarVersion;
    }

    public void setAvatarVersion(Integer avatarVersion) {
        this.avatarVersion = avatarVersion;
    }
}

