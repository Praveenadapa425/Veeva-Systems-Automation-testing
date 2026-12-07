package Test;

import org.testng.annotations.Test;

public class FirstTest {

    @Test
    public void login(){
        System.out.println("Logging in.....");
    }

    @Test
    public void BasicActions(){
        System.out.println("Doing something...");
    }


    @Test
    public void logout(){
        System.out.println("logout.");
    }
}
