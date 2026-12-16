public class TrainingScreenshots_Directory_SlideSet04 {

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 04 Slide 004
    * Screenshot of Schema - Object Classes - top
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet04Slide04Screenshot(DirectoryManagerDriver driver) throws Exception {
        
        driver.setMainWindowBounds(50, 40, 1200, 750);

        driver.selectTabByTitle("My-Company");

        Thread.sleep(1000);

        driver.selectMainNavigation("schema");
        Thread.sleep(1000);

        driver.selectTreePath("Schema", "Object Classes","top");
        Thread.sleep(1000);
        driver.selectTreePath("Schema");
        
        driver.takeScreenshot("DXD_04_Slide004_01.png");

        Thread.sleep(1000);
    }

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 04 Slide 010
    * Screenshot of Schema - new attribute
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet04Slide10Screenshot(DirectoryManagerDriver driver) throws Exception {
        
        driver.setMainWindowBounds(50, 40, 1200, 750);

        driver.selectTabByTitle("My-Company");

        Thread.sleep(1000);

        driver.selectMainNavigation("schema");
        Thread.sleep(1000);

        driver.selectTreePath("Schema","Attributes");
        Thread.sleep(500);

        driver.rightClickTreePath("Schema","Attributes");
        Thread.sleep(500);
        
        driver.takeWindowScreenshot(driver.getMainWindow(), "DXD_04_Slide010_01.png",
        190,700,30,500);

        driver.clickPopupMenuItem("New attribute");
        Thread.sleep(1000); 

        driver.takeWindowScreenshot(driver.getMainWindow(), "DXD_04_Slide010_02.png", 
        7, 245, 0, 138);

   
      java.awt.Window propertiesDialog =
        driver.findVisibleWindowByClassName(
            "siemens.DirXjdiscover.api.nodes.customizer.NodeCustomizerDialog"
        );

        driver.clickButton(
            propertiesDialog,
            "Cancel"
        ); 

        driver.collapseTreePath("Schema","Attributes");

        Thread.sleep(1000);
    }

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 04 Slide 011
    * Screenshot of Attributes - CN Properties
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet04Slide11Screenshot(DirectoryManagerDriver driver) throws Exception {
        
        driver.setMainWindowBounds(50, 40, 1200, 750);

        driver.selectTabByTitle("My-Company");
        Thread.sleep(1000);

        driver.selectMainNavigation("schema");
        Thread.sleep(1000);


        driver.selectTabByComponentName(
            "dirxmanagerschemasearch"
        );

        driver.searchSchema(
            "Attributes",
            "Name and alias",
            "contains",
            "cn"
        );

        Thread.sleep(1000);

        driver.doubleClickTableEntry("Name", "cn");

        Thread.sleep(1000);

        java.awt.Window schemaDialog =
        driver.findVisibleWindowByClassName(
            "siemens.DirXjdiscover.api.nodes.customizer.NodeCustomizerDialog"
        );

        Thread.sleep(500);

        driver.takeWindowScreenshot(schemaDialog, "DXD_04_Slide011_01.png", 8, 8, 0, 8);

        driver.clickButton(
            schemaDialog,
            "Cancel"
        );
        
        Thread.sleep(500);

        driver.selectTabByComponentName(
            "treepanel"
        );
    }

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 04 Slide 014
    * Screenshot of New Object Class Dialog
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet04Slide14Screenshot(DirectoryManagerDriver driver) throws Exception {
        
        driver.setMainWindowBounds(50, 40, 1200, 750);

        driver.selectTabByTitle("My-Company");
        Thread.sleep(1000);

        driver.selectMainNavigation("schema");
        Thread.sleep(1000);

        driver.selectMainNavigation("schema");
        Thread.sleep(500);

        driver.rightClickTreePath("Schema","Object Classes");
        Thread.sleep(500);

        driver.clickPopupMenuItem("New object class");
        Thread.sleep(1000); 

        java.awt.Window schemaDialog =
        driver.findVisibleWindowByClassName(
            "siemens.DirXjdiscover.api.nodes.customizer.NodeCustomizerDialog"
        );

        Thread.sleep(500);

        driver.takeWindowScreenshot(schemaDialog, "DXD_04_Slide014_01.png", 8, 8, 0, 8);

        driver.clickButton(
            schemaDialog,
            "Cancel"
        );
        

    }

    /**
    * Takes a screenshot of the Directory Manager for the DXD Slide Set 04 Slide 015, Slide 016 and Slide 017
    * Screenshots of Schema -  Object Classes Definition for person
    * 
    * @param driver The DirectoryManagerDriver instance
    * @throws Exception If an error occurs during preparation
    */
    public void runDXDSlideSet04Slide15_16_17Screenshot(DirectoryManagerDriver driver) throws Exception {
        
        driver.setMainWindowBounds(50, 40, 1300, 820);

        // slide 15
        driver.selectTabByTitle("My-Company");

        Thread.sleep(1000);

        driver.selectMainNavigation("schema");
        Thread.sleep(1000);

        driver.selectTreePath("Schema","Object Classes","top","person");
        Thread.sleep(500);
        
        driver.scrollMainTreeToBottom();
        Thread.sleep(500);

        driver.takeScreenshot("DXD_04_Slide015_01.png");
      
        Thread.sleep(500);

        // slide 16
        driver.selectTreePath("Schema","Object Classes","top","person","organizationalPerson");
        Thread.sleep(500);

        driver.collapseTreePath("Schema","Object Classes","top","person","organizationalPerson");

        driver.takeScreenshot("DXD_04_Slide016_01.png");
      
        Thread.sleep(500);

        //slide 17
        driver.selectTreePath("Schema","Object Classes","top","person","organizationalPerson","inetOrgPerson");
        Thread.sleep(500);

        driver.scrollMainTree(8);

        driver.takeWindowScreenshot(driver.getMainWindow(), "DXD_04_Slide017_01.png",
        200,65,30,390);

        Thread.sleep(500);

        driver.collapseTreePath("Schema","Object Classes","top","person","organizationalPerson");
        driver.collapseTreePath("Schema","Object Classes","top","person");
        driver.collapseTreePath("Schema","Object Classes","top");
        driver.collapseTreePath("Schema","Object Classes");
        driver.collapseTreePath("Schema");

        Thread.sleep(1000);
    }

    /* Takes a screenshot of the Directory Manager for the DXD Slide Set 04 Slide 018
     * Screenshots of All Attributes from user "Action Maginley"
     * 
     * @param driver The DirectoryManagerDriver instance
     * @throws Exception If an error occurs during preparation
     */
      public void runDXDSlideSet04Slide18Screenshot(DirectoryManagerDriver driver) throws Exception {
        java.awt.Window mainWindow = driver.findMainWindow();

        driver.setMainWindowBounds(50, 40, 1400, 850);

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
            "action",
            "(any)"
        );

        driver.clickButton(
        searchPanel,
        "Search"
        );

        Thread.sleep(1000);

        driver.selectTableEntry("Name","Action Maginley");

        driver.selectTabByTitle("All Attributes");
        Thread.sleep(500);

        driver.takeWindowScreenshot(driver.getMainWindow(), "DXD_04_Slide018_01.png",
        500,150,370,50);

        Thread.sleep(500);

        driver.selectTabByComponentName("treepanel");
        driver.selectFirstTreeNode();

    }
}