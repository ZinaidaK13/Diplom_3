package data;

public class DataHelper {
       public static String getValidPassword() {
        return "Qwerty123!";
    }

    public static String getUniqueEmail() {
        return "test_" + System.currentTimeMillis() + "@stellarburgers.ru";
    }

        public static String getUniqueName() {
        return "User_" + System.currentTimeMillis();
    }

        public static UserData generateValidUser() {
        return new UserData(getUniqueEmail(), getValidPassword(), getUniqueName());
    }

}
