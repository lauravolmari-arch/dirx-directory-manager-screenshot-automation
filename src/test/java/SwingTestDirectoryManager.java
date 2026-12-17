import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

public class SwingTestDirectoryManager {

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
    @Ignore     
    @Test
    public void createScreenshotsDXDSlideSet01() throws Exception {

        TrainingScreenshots_Directory_SlideSet01 screenshots =
            new TrainingScreenshots_Directory_SlideSet01();

        screenshots.runDXDSlideSet01Slide13Screenshot(driver);
    }
    @Ignore   
    @Test
    public void createScreenshotsDXDSlideSet03() throws Exception {

        TrainingScreenshots_Directory_SlideSet03 screenshots =
            new TrainingScreenshots_Directory_SlideSet03();

        screenshots.runDXDSlideSet03Slide18Screenshot(driver);
        screenshots.runDXDSlideSet03Slide19Screenshot(driver);
    }
    @Ignore 
    @Test
    public void createScreenshotsDXDSlideSet04() throws Exception {

        TrainingScreenshots_Directory_SlideSet04 screenshots =
            new TrainingScreenshots_Directory_SlideSet04();

        screenshots.runDXDSlideSet04Slide04Screenshot(driver);
        screenshots.runDXDSlideSet04Slide10Screenshot(driver);
        screenshots.runDXDSlideSet04Slide11Screenshot(driver);
        screenshots.runDXDSlideSet04Slide14Screenshot(driver);
        screenshots.runDXDSlideSet04Slide15_16_17Screenshot(driver);
        screenshots.runDXDSlideSet04Slide18Screenshot(driver);
    }
    @Ignore 
    @Test
    public void createScreenshotsDXDSlideSet06() throws Exception {

        TrainingScreenshots_Directory_SlideSet06 screenshots =
            new TrainingScreenshots_Directory_SlideSet06();

        screenshots.runDXDSlideSet06Slide04Screenshot(driver);
        screenshots.runDXDSlideSet06Slide05Screenshot(driver);
        screenshots.runDXDSlideSet06Slide09Screenshot(driver);
        screenshots.runDXDSlideSet06Slide10Screenshot(driver);
        screenshots.runDXDSlideSet06Slide12Screenshot(driver);
        screenshots.runDXDSlideSet06Slide13Screenshot(driver);
        screenshots.runDXDSlideSet06Slide14Screenshot(driver);
        screenshots.runDXDSlideSet06Slide18Screenshot(driver);
    }

    @Test 
    public void createScreenshotsDXDSlideSet08() throws Exception {

        TrainingScreenshots_Directory_SlideSet08 screenshots =
            new TrainingScreenshots_Directory_SlideSet08();

        //screenshots.runDXDSlideSet08Slide07Screenshot(driver);
        //screenshots.runDXDSlideSet08Slide08_09_10_11_12_13_14_15_16Screenshot(driver);
        //screenshots.runDXDSlideSet08Slide17_18Screenshot(driver);
        screenshots.runDXDSlideSet08Slide20Screenshot(driver);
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
