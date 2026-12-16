public class TrainingScreenshots_Directory_SlideSet01 {

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 01 Slide 013
    * Screenshot of Search Operation - Search Panel
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet01Slide13Screenshot(DirectoryManagerDriver driver) throws Exception {
        driver.setMainWindowBounds(50, 40, 1200, 750);

         driver.selectTabByTitle("My-Company");
        Thread.sleep(1000);

        driver.selectMainNavigation("directoryentries");
        Thread.sleep(3000);
  
        driver.selectTabByComponentName("ldapquicksearchpanel");
        
        driver.searchDirectoryEntry(
            "cn",
            "begins with",
            "abele",
            "Person"
        );

        driver.takeWindowScreenshot(driver.getMainWindow(), "DXD_01_Slide013_01.png",
         190,700,75,330);

        Thread.sleep(500);

        driver.selectTabByComponentName("treepanel");
        Thread.sleep(500);
    }


}