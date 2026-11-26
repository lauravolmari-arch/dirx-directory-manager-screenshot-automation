public class DirectoryTrainingScreenshots {

     /**
     * Takes a screenshot of the Directory Manager for the DXD Slide Set 06 Slide 018
     * Screenshot of Audit Entries
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
    public void runDXDSlideSet06Slide018Screenshot(DirectoryManagerDriver driver) throws Exception {
        
        prepareDXDSlideSet06Slide018Screenshot(driver);

        java.awt.Window mainWindow = driver.findMainWindow();
        driver.setMainWindowBounds(50, 40, 1400, 750);

        driver.selectTabByTitle("My-Company");
        Thread.sleep(1000);

        driver.selectMainNavigation("monitor");
        Thread.sleep(3000);

        javax.swing.JTree tree = driver.findMainTree();
        System.out.println("Monitoring tree found.");

        driver.selectTreePath("DSA", "Audit", "Evaluate Current");
        Thread.sleep(3000);

        driver.search("abele");
        driver.takeScreenshot("DXD_06_Slide018_01.png");
        Thread.sleep(500);

        driver.collapseTreePath("DSA");
        Thread.sleep(2000);
    }

    /**
     * Prepares the Directory Manager for the DXD Slide Set 06 Slide 018 screenshot
     * Changes the telephone number of the entry "Abele" to "+49(89)235-67546" and then back to "+49(89)235-67545"
     * to be able to view audit data
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
      private void prepareDXDSlideSet06Slide018Screenshot(DirectoryManagerDriver driver) throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();

        driver.selectTabByTitle("My-Company");
        Thread.sleep(1000);

        driver.selectMainNavigation("directoryentries");
        Thread.sleep(3000);
  
        driver.selectTabByComponentName("ldapquicksearchpanel");
        
        java.awt.Component searchPanel =
            DirectoryManagerDebug.findByName(
                mainWindow,
                "ldapquicksearchpanel"
            );

        driver.searchDirectoryEntry(
            "cn",
            "begins with",
            "abele"
        );

        driver.clickButton(
        searchPanel,
        "Search"
        );

        Thread.sleep(1000);

        driver.selectTableEntry("Name","Abele");

        driver.selectTabByTitle("All Attributes");

        driver.clickButton(
            mainWindow,
            "Edit"
        );

        Thread.sleep(1000); 

        driver.editTableValue(
            "Name",
            "telephoneNumber",
            "Value",
            "+49(89)235-67546"
        );

        driver.clickButton(
            driver.getMainWindow(),
            "OK"
        );

        Thread.sleep(1000); 

         driver.clickButton(
            mainWindow,
            "Edit"
        );

        Thread.sleep(1000); 

        driver.editTableValue(
            "Name",
            "telephoneNumber",
            "Value",
            "+49(89)235-67545"
        );

        driver.clickButton(
            driver.getMainWindow(),
            "OK"
        );

        Thread.sleep(1000); 
    }

    /**
     * Takes a screenshot of the Directory Manager for the DXD Slide Set 06 Slide 004
     * Screenshot of Directory Entries Overview
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
      public void runDXDSlideSet06Slide04Screenshot(DirectoryManagerDriver driver) throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();
        driver.setMainWindowBounds(50, 40, 1400, 750);

        driver.selectTabByTitle("My-Company");

        Thread.sleep(1000);

        driver.selectMainNavigation("directoryentries");
        Thread.sleep(3000);

        driver.selectTabByComponentName("treepanel");

        driver.takeScreenshot("DXD_06_Slide004_01.png");
        Thread.sleep(2000);
    }

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 06 Slide 005
    * Screenshot of Connections Overview
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet06Slide05Screenshot(DirectoryManagerDriver driver) throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();
        driver.setMainWindowBounds(50, 40, 1400, 750);

        driver.selectTabByTitle("Home");

        Thread.sleep(1000); 

        driver.selectMainNavigation("start");

        driver.takeScreenshot("DXD_06_Slide005_01.png"
        );

        Thread.sleep(1000);
    }

     /**
     * Takes a screenshot of the Directory Manager for the DXD Slide Set 06 Slide 009
     * Two Screenshots of Server Properties
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
    public void runDXDSlideSet06Slide09Screenshot(DirectoryManagerDriver driver) throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();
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

        driver.takeWindowScreenshot(propertiesDialog, "DXD_06_Slide009_01.png",8,8,0,8);
        Thread.sleep(1000);

        driver.clickButton(
            propertiesDialog,
            "Cancel"
        );

        Thread.sleep(1000);

        //open "My-Company (SSL)" server properties
        driver.selectTableEntry(
            "Name",
            "My-Company (SSL)"
        );

        driver.clickButton(
            driver.getMainWindow(),
            "Properties..."
        );
        Thread.sleep(2000);

        propertiesDialog =
        driver.findVisibleWindowByClassName(
            "siemens.DirXjdiscover.api.ldap.dialogs.LdapServerDialog"
        );

        Thread.sleep(1000);

        driver.setTextFieldByLabel(
            propertiesDialog,
            "Description:",
            "Atos DE"
        );

        driver.setTextFieldByLabel(
            propertiesDialog,
            "Search base:",
            "o=Atos,c=DE"
        );

        driver.setTextFieldByLabel(
            propertiesDialog,
            "Default User DN:",
            "cn=admin,o=Atos,c=DE"
        );

        driver.setTextFieldByLabel(
            propertiesDialog,
            "Name:",
            "Atos DE (SSL)"
        );

        Thread.sleep(1000);

        driver.takeWindowScreenshot(propertiesDialog, "DXD_06_Slide009_02.png",8,8,0,8);
        Thread.sleep(1000);

        driver.clickButton(
            propertiesDialog,
            "Cancel"
        );

        Thread.sleep(1000);
    }

     /**
     * Takes a screenshot of the Directory Manager for the DXD Slide Set 06 Slide 010
     * Screenshot of Configuration Subentries
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
    public void runDXDSlideSet06Slide10Screenshot(DirectoryManagerDriver driver) throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();
        driver.setMainWindowBounds(50, 40, 1400, 750);

        driver.selectTabByTitle("My-Company");

        Thread.sleep(1000);

        driver.selectMainNavigation("configuration");
        Thread.sleep(3000);

        driver.takeScreenshot("DXD_06_Slide010_01.png");
        Thread.sleep(2000);
    }

     /**
     * Takes a screenshot of the Directory Manager for the DXD Slide Set 06 Slide 012
     * Screenshot of ;onitoring -> LDAP -> Defaults
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
    public void runDXDSlideSet06Slide12Screenshot(DirectoryManagerDriver driver) throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();
        driver.setMainWindowBounds(50, 40, 1400, 800);

        driver.selectTabByTitle("My-Company");

        Thread.sleep(1000);

        driver.selectMainNavigation("monitor");
        Thread.sleep(2000);

        driver.selectTreePath("DSA");
        Thread.sleep(2000);
        driver.selectTreePath("LDAP", "Defaults");
        Thread.sleep(2000);

        driver.takeScreenshot("DXD_06_Slide012_01.png");
        Thread.sleep(500);

        driver.collapseTreePath("DSA");
        driver.collapseTreePath("LDAP");
        Thread.sleep(2000);
    }

     /**
     * Takes a screenshot of the Directory Manager for the DXD Slide Set 06 Slide 013
     * Screenshot of Monitoring -> DSA -> MIB -> NMI Show
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
    public void runDXDSlideSet06Slide13Screenshot(DirectoryManagerDriver driver) throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();
        driver.setMainWindowBounds(50, 40, 1400, 800);

        driver.selectTabByTitle("My-Company");

        Thread.sleep(1000);

        driver.selectMainNavigation("monitor");
        Thread.sleep(2000);

        driver.collapseTreePath("LDAP");
        Thread.sleep(500);

        driver.selectTreePath("DSA","MIB","NMI Show");
        Thread.sleep(2000);
        
        driver.takeScreenshot("DXD_06_Slide013_01.png");
        Thread.sleep(500);

        driver.collapseTreePath("DSA","MIB");
        Thread.sleep(500);
        driver.collapseTreePath("DSA");
        Thread.sleep(2000);
    }

    /**
     * Takes a screenshot of the Directory Manager for the DXD Slide Set 06 Slide 014
     * Screenshot of Monitoring -> DSA -> DBAM -> DBAM DevInfo
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
    public void runDXDSlideSet06Slide14Screenshot(DirectoryManagerDriver driver) throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();
        driver.setMainWindowBounds(50, 40, 1400, 800);

        driver.selectTabByTitle("My-Company");

        Thread.sleep(1000);

        driver.selectMainNavigation("monitor");
        Thread.sleep(2000);
        driver.collapseTreePath("LDAP");
        Thread.sleep(500);

        driver.selectTreePath("DSA","DBAM","DBAM DevInfo");
        Thread.sleep(2000);
        
        driver.takeScreenshot("DXD_06_Slide014_01.png");
        Thread.sleep(500);

        driver.collapseTreePath("DSA","DBAM");
        Thread.sleep(500);
        driver.collapseTreePath("DSA");
        Thread.sleep(2000);
    }

    /**
     * Takes a screenshot of the Directory Manager for the DXD Slide Set 06 Slide 016
     * Screenshot of Script Overview
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
    public void runDXDSlideSet06Slide16Screenshot(DirectoryManagerDriver driver) throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();
        driver.setMainWindowBounds(50, 40, 1400, 800);

        driver.selectTabByTitle("Home");

        // TODO auf meinem Testsystem ist kein scripts Folder
        Thread.sleep(1000);
        driver.selectMainNavigation("scripts");
        Thread.sleep(2000);

        driver.selectTreePath("Script Folders","scripts","nmi_show.adm");
        Thread.sleep(2000);
        
        driver.takeScreenshot("DXD_06_Slide014_01.png");
        Thread.sleep(500);

        driver.collapseTreePath("Script Folders","scripts");
        Thread.sleep(500);
        driver.collapseTreePath("DSA");
        Thread.sleep(2000);
    }
}
