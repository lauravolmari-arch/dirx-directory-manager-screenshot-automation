public class TrainingScreenshots_Directory_SlideSet03 {

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 03 Slide 018
    * Screenshot of Connections Overview - Properties Button
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet03Slide18Screenshot(DirectoryManagerDriver driver) throws Exception {
        
        driver.setMainWindowBounds(50, 40, 1200, 750);

        driver.selectTabByTitle("Home");

        Thread.sleep(1000); 

        driver.selectMainNavigation("start");

        driver.takeScreenshot("DXD_03_Slide018_01.png");

        Thread.sleep(1000);
    }

     /**
     * Takes a screenshot of the Directory Manager for the DXD Slide Set 03 Slide 019
     * Two Screenshots of (standard) Server Properties
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
    public void runDXDSlideSet03Slide19Screenshot(DirectoryManagerDriver driver) throws Exception {
        
        driver.setMainWindowBounds(50, 40, 1400, 750);

        driver.selectTabByTitle("Home");

        driver.selectMainNavigation("start"); // Connections

        //open "My-Company" server properties
        driver.selectTableEntry(
            "Name",
            "My-Company"
        );

        driver.clickButton(
            driver.getMainWindow(),
            "Properties..."
        );
        Thread.sleep(2000);

        java.awt.Window propertiesDialog =
        driver.findVisibleWindowByClassName(
            "siemens.DirXjdiscover.api.ldap.dialogs.LdapServerDialog"
        );

        // Remove focus/caret from current selected field
        driver.selectRadioButton(
            propertiesDialog,
            "Simple bind"
        );
         Thread.sleep(500);

        driver.takeWindowScreenshot(propertiesDialog, "DXD_03_Slide019_01.png",8,8,0,8);
        Thread.sleep(1000);

        driver.clickButton(
            propertiesDialog,
            "Cancel"
        );

        Thread.sleep(1000);
    }

}