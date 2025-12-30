package reporting;


import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

    private static ThreadLocal<ExtentTest> extentTest1 = new ThreadLocal<>();

    public static void setTest(ExtentTest test){
        extentTest1.set(test);
    }

    public static ExtentTest getTest(){
       return extentTest1.get();
    }

}
