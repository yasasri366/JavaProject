public class User {
    private String username;
    private String contact;
    private String password;
    private int age;
    private int userClass;

    public User(String username, String contact, String password, int age, int userClass) {
        this.username = username;
        this.contact = contact;
        this.password = password;
        this.age = age;
        this.userClass = userClass;
    }

    public String getUsername() { return username; }
    public int getUserClass() { return userClass; }
    public void setUserClass(int userClass) { this.userClass = userClass; }
}

