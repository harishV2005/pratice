package learn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;


public class TestNGTest {
    WebDriver dr;


    @BeforeClass
    public void dis()
    {
       
        dr=new ChromeDriver();
       // System.out.println("control in before class");
          dr.get("https://testautomationpractice.blogspot.com/");
    }


    @BeforeMethod
    public void bm()
    {
       // dr.get("https://testautomationpractice.blogspot.com/");
       // System.out.println("Title  + " + dr.getTitle());
       // System.out.println("control in before method");
    }


    @Test(priority=1)
    public void name() throws Exception
    {
        dr.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("harish");
       // System.out.println("control in the name test");
        Thread.sleep(1000);
    }


    @Test(priority=1,invocationCount = 3)
    public void email() throws Exception{
        WebElement em=dr.findElement(By.xpath("//*[@id=\"email\"]"));
        em.sendKeys("harishvenkatachalam21@gmail.com");
        System.out.println("invocationcount");
       // em.sendKeys("send.ENTER");
        System.out.println("control in the email");
    }


    @Test 
    public void hardassert()
    {
        String str=dr.getTitle();
        Assert.assertEquals(str,"Automation Testing Practice","it is a wrong website");
        System.out.println("hard-assert");
    }


    @Test 
    public void SoftAssert()
    {
        WebElement sm=dr.findElement(By.xpath("//*[@id=\"samsung\"]"));
        String cm=sm.getText();
        String str=dr.getTitle();
        SoftAssert as=new SoftAssert();
        as.assertEquals(cm,"Samsung","wrong item found");
        as.assertEquals(str,"Automation Testing Practice","wrong title found");
        as.assertTrue(true,"its working properly");
        as.assertAll();
    }


    @AfterMethod
    public void am()
    {
        System.out.println("control in After Method");
    }


    @AfterClass
    public void ac() throws Exception
    {
        //System.out.println("control in After class");
        Thread.sleep(4000);
        dr.quit();
    }
}
