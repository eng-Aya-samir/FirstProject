package dayFour;

import java.util.Objects;

public class Login {
    String username;
    String password;

    public Login( String username,String password){
        if(Objects.equals(password, "Route1183")) {
            System.out.println("hello " + username + " , welcome back!");
        }else{
            System.out.println("incorrect password");
        }
    }
}
