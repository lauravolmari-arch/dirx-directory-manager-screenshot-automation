import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

public class DirectoryManagerSwingTest {

    private static DirectoryManagerDriver driver;

    @BeforeClass
    public static void startAndLoginDXDManager() throws Exception {
        driver = new DirectoryManagerDriver();

        System.out.println("Starting Directory Manager...");

        driver.startDirectoryManager();
        driver.initializeRobot();
        driver.installDirxContextClassLoaderOnEdt();
        Thread.sleep(5000);

        java.awt.Window loginDialog = driver.findLoginDialog();
        System.out.println("LdapBindDialog found.");

        driver.login(loginDialog, "cn=admin,o=My-Company");
        Thread.sleep(1000);

        driver.findMainWindow();
    }
 
    @Test
    public void createScreenshotDXDSlideSet06Slide018() throws Exception {
        new DirectoryTrainingScreenshots().runDXDSlideSet06Slide018Screenshot(driver);
    }

    @Test
    public void createScreenshotDXDSlideSet06Slide04() throws Exception {
        new DirectoryTrainingScreenshots().runDXDSlideSet06Slide04Screenshot(driver);
    }

    @Test
    public void createScreenshotDXDSlideSet06Slide05() throws Exception {
        new DirectoryTrainingScreenshots().runDXDSlideSet06Slide05Screenshot(driver);
    }
    
    @Test
    public void createScreenshotDXDSlideSet06Slide09() throws Exception {
        new DirectoryTrainingScreenshots().runDXDSlideSet06Slide09Screenshot(driver);
    }
    @Test
    public void createScreenshotDXDSlideSet06Slide10() throws Exception {
        new DirectoryTrainingScreenshots().runDXDSlideSet06Slide10Screenshot(driver);
    }

    @Test 
    public void createScreenshotDXDSlideSet06Slide12() throws Exception {
        new DirectoryTrainingScreenshots().runDXDSlideSet06Slide12Screenshot(driver);
    }

    @Test
    public void createScreenshotDXDSlideSet06Slide13() throws Exception {
        new DirectoryTrainingScreenshots().runDXDSlideSet06Slide13Screenshot(driver);
    }

    @Test
    public void createScreenshotDXDSlideSet06Slide14() throws Exception {
        new DirectoryTrainingScreenshots().runDXDSlideSet06Slide14Screenshot(driver);
    }

    @Ignore 
    @Test
    public void checkElements() throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();

        driver.selectTabByTitle("Home");

        Thread.sleep(1000); 

        driver.selectMainNavigation("start");

        driver.takeScreenshot(
            "06_Slide05_01.png"
        );

        Thread.sleep(1000);
    }

    @AfterClass
    public static void cleanUp() {
        if (driver != null) {
            driver.cleanUp();
        }
    }
}
