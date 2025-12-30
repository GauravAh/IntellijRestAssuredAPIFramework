package reporting;

public class ExtentLogger {

    public static void logInfo(String msg){
        ExtentTestManager.getTest().info(msg);
    }

    public static void logJson(String json) {
        ExtentTestManager.getTest().info("<pre>" + json + "</pre>");
    }
}
