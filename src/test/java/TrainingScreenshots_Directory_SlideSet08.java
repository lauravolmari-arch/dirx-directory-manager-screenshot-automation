public class TrainingScreenshots_Directory_SlideSet08 {

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 08 Slide 07
    * Screenshot of Configuration - Root
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet08Slide07Screenshot(DirectoryManagerDriver driver) throws Exception {
        driver.setMainWindowBounds(50, 40, 1250, 750);

         driver.selectTabByTitle("My-Company");
        Thread.sleep(1000);

        driver.selectMainNavigation("configuration");
        Thread.sleep(3000);
  
        driver.takeWindowScreenshot(driver.getMainWindow(), "DXD_08_Slide007_01.png",
         7,7,0,280);

        Thread.sleep(500);
    }

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 08 Slide 08, Slide 09, Slide 10
    * Screenshot of Configuration - LdapConfiguration - General (Slide 08)
    * Screenshot of Configuration - LdapConfiguration - Cache (Slide 09)
    * Screenshot of Configuration - LdapConfiguration - User Filtering (Slide 10)
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet08Slide08_09_10Screenshot(DirectoryManagerDriver driver) throws Exception {
        driver.setMainWindowBounds(50, 40, 1250, 800);

         driver.selectTabByTitle("My-Company");
        Thread.sleep(1000);

        driver.selectMainNavigation("configuration");
        Thread.sleep(3000);

        driver.selectTreePath("Root", "LDAP Configuration Subentries","cn=ldapConfiguration");
        Thread.sleep(1000);

        driver.selectTabByTitle("General");
        Thread.sleep(500);
  
        driver.takeScreenshot("DXD_08_Slide008_01.png");
        Thread.sleep(500);

        driver.selectTabByTitle("Cache");
        Thread.sleep(500);
  
        driver.takeScreenshot("DXD_08_Slide009_01.png");
        Thread.sleep(500);

        driver.selectTabByTitle("User Filtering");
        Thread.sleep(500);

        driver.takeScreenshot("DXD_08_Slide010_01.png");
        Thread.sleep(500);

        driver.collapseTreePath("Root", "LDAP Configuration Subentries");

    }


}