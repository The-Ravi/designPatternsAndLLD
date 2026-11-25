package builderDesignPattern;

public class User {
    private final String name;
    private final String emailId;
    private final int userId;

    private User(UserBuilder builder){
        this. name = builder.name;
        this.emailId = builder.emailId;
        this.userId = builder.userId;
    }

    public String getName() {
        return name;
    }

    public String getEmailId() {
        return emailId;
    }

    public int getUserId() {
        return userId;
    }

    static class UserBuilder{
        private String name;
        private String emailId;
        private int userId;

        public UserBuilder(){

        }

        public UserBuilder setName(String name){
            this.name = name;
            return this;
        }

        public UserBuilder setEmailId(String emailId){
            this.emailId = emailId;
            return this;
        }

        public UserBuilder setUserId(int userId){
            this.userId = userId;
            return this;
        }

        public User build(){
            User user = new User(this);
            return user;
        }
    }
}
