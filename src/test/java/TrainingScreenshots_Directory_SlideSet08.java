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
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 08
    * Slide 08, Slide 09, Slide 10, Slide 11, Slide 12, Slide 13, Slide 14, Slide 15, Slide 16
    * Screenshot of Configuration - LdapConfiguration - General (Slide 08)
    * Screenshot of Configuration - LdapConfiguration - Cache (Slide 09)
    * Screenshot of Configuration - LdapConfiguration - User Filtering (Slide 10)
    * Screenshot of Configuration - LdapConfiguration - IP Filtering (Slide 11)
    * Screenshot of Configuration - LdapConfiguration - Flow control (Slide 12)
    * Screenshot of Configuration - LdapConfiguration - Ldap V2 settings (Slide 13)
    * Screenshot of Configuration - LdapConfiguration - ExtOp Users (Slide 14)
    * Screenshot of Configuration - LdapConfiguration - User Policies (Slide 15)
    * Screenshot of Configuration - LdapConfiguration - Service controls (Slide 16)
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet08Slide08_09_10_11_12_13_14_15_16Screenshot(DirectoryManagerDriver driver) throws Exception {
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

        driver.selectTabByTitle("IP Filtering");
        Thread.sleep(500);

        driver.takeScreenshot("DXD_08_Slide011_01.png");
        Thread.sleep(500);

        driver.selectTabByTitle("Flow control");
        Thread.sleep(500);

        driver.takeScreenshot("DXD_08_Slide012_01.png");
        Thread.sleep(500);

        driver.selectTabByTitle("Ldap V2 settings");
        Thread.sleep(500);  

        driver.takeScreenshot("DXD_08_Slide013_01.png");
        Thread.sleep(500);

        driver.selectTabByTitle("ExtOp Users");
        Thread.sleep(500);

        driver.takeWindowScreenshot(driver.getMainWindow(), "DXD_08_Slide014_01.png",
         7,7,0,150);
        Thread.sleep(500);

        driver.selectTabByTitle("User Policies");
        Thread.sleep(500);

        driver.clickButton(
            driver.getMainWindow(),
            "Edit"
        );
        Thread.sleep(500);
        
        driver.clickButtonByTooltip(
            "Adds a new item (Insert)"
        );

        //resize properties dialog 
        driver.resizeDialog(
            "siemens.DirXjdiscover.api.dialogs.LdapPolicyPropertiesDialog",
            650,
            500,
            400,
            290
        );

        driver.takeScreenshot("DXD_08_Slide015_01.png");
        Thread.sleep(500);

        java.awt.Window propertiesDialog =
        driver.findVisibleWindowByClassName(
            "siemens.DirXjdiscover.api.dialogs.LdapPolicyPropertiesDialog"
        );

        //close properties dialog
        driver.clickButton(
            propertiesDialog,
            "Cancel"
        );
        Thread.sleep(500);

        driver.clickButton(
            driver.getMainWindow(),
            "OK"
        );
        Thread.sleep(500);

        driver.selectTabByTitle("Service controls");
        Thread.sleep(500);
        
        driver.takeScreenshot("DXD_08_Slide016_01.png");


        driver.collapseTreePath("Root", "LDAP Configuration Subentries");

    }


    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 08 Slide 17, Slide 18
    * Screenshot of Configuration - ldap Audit - General (Slide 17)
    * Screenshot of Configuration - ldap Audit - Operations (Slide 18)
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet08Slide17_18Screenshot(DirectoryManagerDriver driver) throws Exception {
        driver.setMainWindowBounds(50, 40, 1250, 750);

         driver.selectTabByTitle("My-Company");
        Thread.sleep(1000);

        driver.selectMainNavigation("configuration");
        Thread.sleep(3000);

        driver.selectTreePath("Root", "LDAP Configuration Subentries","cn=ldapAudit");
        Thread.sleep(1000);

        driver.takeScreenshot("DXD_08_Slide017_01.png");
        Thread.sleep(500);

        driver.selectTabByTitle("Operations");
        Thread.sleep(500);

        driver.takeScreenshot("DXD_08_Slide018_01.png");
        
        Thread.sleep(500);
    }

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 08 Slide 20
    * Screenshot of Monitoring - LDAP - MIB - Static Info
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet08Slide20Screenshot(DirectoryManagerDriver driver) throws Exception {
        driver.setMainWindowBounds(50, 40, 1250, 800);

         driver.selectTabByTitle("My-Company");
        Thread.sleep(1000);

        driver.selectMainNavigation("monitor");
        Thread.sleep(2000);

        driver.selectTreePath("LDAP", "MIB","Static Info");
        Thread.sleep(2000);

        driver.clickButton(
            driver.getMainWindow(),
            "Refresh"
        );
        Thread.sleep(500);

        driver.takeScreenshot("DXD_08_Slide020_01.png");
        
        Thread.sleep(500);
    }

}