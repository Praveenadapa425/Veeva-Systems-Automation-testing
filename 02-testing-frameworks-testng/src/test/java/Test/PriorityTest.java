package Test;

import org.testng.annotations.Test;

public class PriorityTest {
    @Test(priority = -1)
    public void login(){
        System.out.println("Logging in.....");
    }

    @Test(priority = 0)
    public void BasicActions(){
        System.out.println("Doing something...");
    }


    @Test(priority = 2)
    public void logout(){
        System.out.println("logout.");
    }
}
