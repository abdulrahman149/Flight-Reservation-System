public abstract class User {
    public String name;
    public String username,password;

    public User(String name,String username, String password){
        this.name=name;
        this.username=username;
        this.password=password;
    }

    public void setUsername(String username){
        this.password=password;
    }

    public void setPassword(String password){
        this.password=password;
    }
}
