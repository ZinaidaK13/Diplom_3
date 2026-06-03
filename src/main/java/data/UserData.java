package data;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserData {
    private final String email;
    private final String password;
    private final String name;


    //API
    public static final String USER_DELETE_ENDPOINT="/api/auth/user";
    public static final String USER_LOGIN_ENDPOINT = "/api/auth/login";
    public static final String USER_CREATE_ENDPOINT = "/api/auth/register";
}
