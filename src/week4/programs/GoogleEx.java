package week4.programs;

class GoogleAccount{
    int id;
    String pwd;

    public int getId() {
        return id;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }
}

public class GoogleEx {
    public static void main(String[] args) {
        GoogleAccount obj = new GoogleAccount(101,"12345");

        obj.setPwd("15422");
        System.out.println(obj.pwd);


    }
}
