public interface Authenticatable {
    void generateOTP();

    boolean verifyOTP(String otp);

    boolean verifyUserName(String userName);

    boolean verifyPassword(String password);

}