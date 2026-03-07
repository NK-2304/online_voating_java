import java.util.Random;

public abstract class User implements Authenticatable {

    private String userName;
    private String password;
    private String generatedOTP;

    public User(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    abstract void showMenu();

    public String getUserName() {
        return this.userName;
    }

    @Override
    public void generateOTP() {
        this.generatedOTP = String.format("%06d", new Random().nextInt(900000) + 100000);
        System.out.println("[SECURE] OTP for " + userName + ": " + generatedOTP);
    }

    @Override
    public boolean verifyOTP(String otp) {
        return otp.equals(this.generatedOTP);
    }

    @Override
    public boolean verifyUserName(String inputName) {
        // We compare the input to 'this.userName' (the field in this object)
        return this.userName != null && this.userName.equals(inputName);
    }

    @Override
    public boolean verifyPassword(String inputPassword) {
        // We compare the input to 'this.password'
        return this.password != null && this.password.equals(inputPassword);
    }
}