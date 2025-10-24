package entity;

public class User {

    private String uuid;
    private String name;
    private String email;
    private String password;
    private String role;
    private String avatarId;
    private Integer avatarVersion;

    public User() {}

    public User(String uuid, String name, String email, String password, String role, String avatarId, Integer avatarVersion) {
        this.uuid = uuid;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.avatarId = avatarId;
        this.avatarVersion = avatarVersion;
    }

    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

