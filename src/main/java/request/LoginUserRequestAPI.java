package request;

public class LoginUserRequestAPI {
    private  String email;
    private String password;

    public LoginUserRequestAPI(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public LoginUserRequestAPI() {
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
