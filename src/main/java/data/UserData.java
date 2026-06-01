package data;

public class UserData {
    private final String email;
    private final String password;
    private final String name;

    public UserData(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getName() { return name; }

    //API
    public static final String USER_DELETE_ENDPOINT="/api/auth/user";
    public static final String USER_LOGIN_ENDPOINT = "/api/auth/login";
}
