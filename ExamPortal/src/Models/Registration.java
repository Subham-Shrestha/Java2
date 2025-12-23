package Models;

public class Registration extends Role {
    public String Uname;
    public String password;

    public Registration(String role, String uname, String password) {
        super(role);
        Uname = uname;
        this.password = password;
    }

    public String getUname() {
        return Uname;
    }

    public void setUname(String uname) {
        Uname = uname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
