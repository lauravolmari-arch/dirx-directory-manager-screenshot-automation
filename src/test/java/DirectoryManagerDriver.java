import org.assertj.swing.core.BasicRobot;
import org.assertj.swing.edt.GuiActionRunner;
import org.assertj.swing.fixture.JListFixture;
import org.assertj.swing.fixture.JTextComponentFixture;

import javax.imageio.ImageIO;
import javax.swing.AbstractButton;
import javax.swing.Action;
import javax.swing.InputMap;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenuItem;
import javax.swing.JPasswordField;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButton;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.ListCellRenderer;
import javax.swing.ListModel;
import javax.swing.SwingUtilities;
import javax.swing.text.JTextComponent;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.TreeModel;
import javax.swing.tree.TreePath;

import java.awt.Component;
import java.awt.Container;
import java.awt.Rectangle;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

import java.io.File;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class DirectoryManagerDriver {

    private static URLClassLoader dirxClassLoader;
    private org.assertj.swing.core.Robot robot;
    private Window mainWindow;

    public DirectoryManagerDriver() {
    }

    public void initializeRobot() {
        robot = BasicRobot.robotWithCurrentAwtHierarchy();
    }

    public org.assertj.swing.core.Robot getRobot() {
        if (robot == null) {
            initializeRobot();
        }
        return robot;
    }

    public Thread startDirectoryManager() {
        try {
            String dirxHome = System.getProperty("dirx.manager.home");
            if (dirxHome == null || dirxHome.isBlank()) {
                dirxHome = "C:\\Program Files\\DirX\\Directory Managerv33";
            }

            List<URL> jarUrls = new ArrayList<>();
            addJarsFromDirectory(jarUrls, Path.of(dirxHome, "lib").toFile());
            addJarsFromDirectory(jarUrls, Path.of(dirxHome, "lib", "ext").toFile());
            addJarsFromDirectory(jarUrls, Path.of(dirxHome, "modules").toFile());

            System.out.println("Loading " + jarUrls.size() + " DirX JARs from " + dirxHome);

            dirxClassLoader = new URLClassLoader(
                    jarUrls.toArray(new URL[0]),
                    ClassLoader.getSystemClassLoader()
            );
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Could not initialize DirX class loader", e);
        }

        Thread applicationThread = new Thread(() -> {
            try {
                Thread.currentThread().setContextClassLoader(dirxClassLoader);
                Class<?> mainClass = Class.forName(
                        "solutions.dirx.directory.manager.DirXDirectoryManager",
                        true,
                        dirxClassLoader
                );
                Method mainMethod = mainClass.getMethod("main", String[].class);
                mainMethod.invoke(null, (Object) new String[0]);
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Could not start DirX Directory Manager", e);
            }
        }, "DirX-Directory-Manager-Thread");

        applicationThread.start();
        return applicationThread;
    }

    private void addJarsFromDirectory(List<URL> jarUrls, File directory) throws Exception {
        if (!directory.isDirectory()) {
            throw new IllegalStateException("DirX JAR directory not found: " + directory.getAbsolutePath());
        }

        File[] jars = directory.listFiles(file ->
                file.isFile() && file.getName().toLowerCase().endsWith(".jar"));
        if (jars == null) {
            return;
        }

        Arrays.sort(jars, Comparator.comparing(File::getName));
        for (File jar : jars) {
            jarUrls.add(jar.toURI().toURL());
        }
    }

    public void installDirxContextClassLoaderOnEdt() throws Exception {
        for (int attempt = 0; attempt < 100 && dirxClassLoader == null; attempt++) {
            Thread.sleep(50);
        }
        if (dirxClassLoader == null) {
            throw new IllegalStateException("DirX class loader is not initialized.");
        }

        javax.swing.SwingUtilities.invokeAndWait(() ->
                Thread.currentThread().setContextClassLoader(dirxClassLoader));
    }

    public Window findWindow(String classNameFragment, long timeoutMilliseconds)
            throws InterruptedException {
        long deadline = System.currentTimeMillis() + timeoutMilliseconds;
        while (System.currentTimeMillis() < deadline) {
            for (Window window : Window.getWindows()) {
                if (window.isVisible()
                        && window.getClass().getName().contains(classNameFragment)) {
                    return window;
                }
            }
            Thread.sleep(200);
        }
        throw new IllegalStateException(classNameFragment + " window not found.");
    }

    public Window findLoginDialog()
        throws Exception {

        final long timeoutMs = 10000;

        // Maybe already open
        Window dialog = findVisibleLoginDialog();

        if (dialog != null) {
            return dialog;
        }

        System.out.println(
                "Login dialog not found. "
                + "Opening connection My-Company..."
        );

        selectTabByTitle("Home");

        selectMainNavigation("start"); // Connections

        robot.waitForIdle();

        doubleClickTableEntry(
                "Name",
                "My-Company"
        );

        long deadline =
                System.currentTimeMillis()
                + timeoutMs;

        while (System.currentTimeMillis()
                < deadline) {

            dialog = findVisibleLoginDialog();

            if (dialog != null) {

                System.out.println(
                        "LdapBindDialog found."
                );

                return dialog;
            }

            Thread.sleep(200);
        }

        throw new IllegalStateException(
                "LdapBindDialog was not found within "
                + timeoutMs
                + " ms after opening My-Company."
        );
    }

    private Window findVisibleLoginDialog() {

        for (Window window :
                Window.getWindows()) {

            if (window.isShowing()
                    && window.getClass()
                            .getName()
                            .contains(
                                "LdapBindDialog"
                            )) {

                return window;
            }
        }

        return null;
    }

    public Window findMainWindow() throws InterruptedException {
        mainWindow = findWindow("MainWindow", 5000);
        return mainWindow;
    }

    public Window getMainWindow() {
        if (mainWindow == null || !mainWindow.isShowing()) {
            mainWindow = findVisibleMainWindow();
        }
        if (mainWindow == null) {
            throw new IllegalStateException("MainWindow has not been found.");
        }
        return mainWindow;
    }

    private Window findVisibleMainWindow() {
        for (Window window : Window.getWindows()) {
            if (window.isVisible()
                    && window.getClass().getName().contains("MainWindow")) {
                return window;
            }
        }
        return null;
    }

    public void login(Window loginDialog, String userDn) throws Exception {
        String password = System.getenv("DIRX_ADMIN_PASSWORD");
        login(loginDialog, userDn, password);
    }

    public void login(Window loginDialog, String userDn, String password) throws Exception {
        if (password == null || password.isBlank()) {
            throw new IllegalStateException("Environment variable DIRX_ADMIN_PASSWORD is not set.");
        }

        JTextField userDnField = findUserDnField(loginDialog);
        JPasswordField passwordField = findComponent(loginDialog, JPasswordField.class);
        AbstractButton okButton = findButton(loginDialog, "OK");

        if (userDnField == null) {
            throw new IllegalStateException("User DN field not found.");
        }
        if (passwordField == null) {
            throw new IllegalStateException("Password field not found.");
        }
        if (okButton == null) {
            throw new IllegalStateException("OK button not found.");
        }

        new JTextComponentFixture(robot, userDnField).setText(userDn);
        new JTextComponentFixture(robot, passwordField).setText(password);
        robot.click(okButton);

        waitUntilWindowIsClosed(loginDialog, 15000);
        System.out.println("Login dialog closed.");
    }

    public JTextField findUserDnField(Component component) {
        if (component instanceof JTextField) {
            JTextField field = (JTextField) component;
            if (field.getClass().getName().contains("MandatoryBorderlessTextField")) {
                return field;
            }
        }
        if (component instanceof Container) {
            for (Component child : ((Container) component).getComponents()) {
                JTextField result = findUserDnField(child);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }

    public <T extends Component> T findComponent(Component root, Class<T> componentType) {
        if (componentType.isInstance(root)) {
            return componentType.cast(root);
        }
        if (root instanceof Container) {
            for (Component child : ((Container) root).getComponents()) {
                T result = findComponent(child, componentType);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }

    public AbstractButton findButton(Component root, String buttonText) {
        if (root instanceof AbstractButton) {
            AbstractButton button = (AbstractButton) root;
            if (buttonText.equals(button.getText())) {
                return button;
            }
        }
        if (root instanceof Container) {
            for (Component child : ((Container) root).getComponents()) {
                AbstractButton result = findButton(child, buttonText);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }

    public void scrollMainTreeToBottom() {

        JTree tree = findMainTree();

        GuiActionRunner.execute(() -> {

            int rowCount = tree.getRowCount();

            if (rowCount == 0) {
                throw new IllegalStateException(
                    "Main tree contains no visible rows."
                );
            }

            int lastRow = rowCount - 1;

            tree.scrollRowToVisible(lastRow);
        });

        robot.waitForIdle();

        System.out.println(
            "Scrolled main tree to bottom."
        );
    }

    public void waitUntilWindowIsClosed(Window window, long timeoutMilliseconds)
            throws InterruptedException {
        long deadline = System.currentTimeMillis() + timeoutMilliseconds;
        while (window.isShowing() && System.currentTimeMillis() < deadline) {
            Thread.sleep(200);
        }
        if (window.isShowing()) {
            throw new IllegalStateException("Login dialog did not close within "
                    + timeoutMilliseconds + " ms.");
        }
    }

   public void setTextFieldByLabel(
        Component root,
        String labelText,
        String value) {

        JLabel label =
                findLabel(root, labelText);

        if (label == null) {
            throw new IllegalStateException(
                    "Label not found: " + labelText
            );
        }

        JTextComponent textField =
                findTextComponentNearLabel(label);

        if (textField == null) {
            throw new IllegalStateException(
                    "Text field not found for label: "
                    + labelText
            );
        }

        JTextComponentFixture fixture =
                new JTextComponentFixture(
                        robot,
                        textField
                );

        fixture.setText(value);

        robot.waitForIdle();

        System.out.println(
                "Set field "
                + labelText
                + " to: "
                + value
        );
    }

    private JLabel findLabel(
        Component root,
        String labelText) {

        if (root instanceof JLabel) {
            JLabel label = (JLabel) root;

            if (labelText.equals(label.getText())
                    && label.isShowing()) {

                return label;
            }
        }

        if (root instanceof Container) {
            for (Component child :
                    ((Container) root).getComponents()) {

                JLabel result =
                        findLabel(
                                child,
                                labelText
                        );

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    private JTextComponent findTextComponentNearLabel(
        JLabel label) {

        Container parent = label.getParent();

        if (parent == null) {
            return null;
        }

        Component[] components =
                parent.getComponents();

        int labelIndex = -1;

        for (int i = 0; i < components.length; i++) {

            if (components[i] == label) {
                labelIndex = i;
                break;
            }
        }

        if (labelIndex < 0) {
            return null;
        }

        /*
        * Inspect the components following the label.
        * The input field may either be the next component directly
        * or be nested inside a DirX wrapper component.
        */
        for (int i = labelIndex + 1;
            i < components.length;
            i++) {

            Component candidate =
                    components[i];

            /*
            * Stop when the next label starts.
            * Otherwise we might accidentally pick the input field
            * belonging to the next property.
            */
            if (candidate instanceof JLabel) {
                break;
            }

            JTextComponent textComponent =
                    findChildByType(
                            candidate,
                            JTextComponent.class
                    );

            if (textComponent != null
                    && textComponent.isShowing()) {

                return textComponent;
            }
        }

        return null;
    }

    public void selectRadioButton(
        Component root,
        String buttonText) {

        AbstractButton button =
                findButton(root, buttonText);

        if (button == null) {
            throw new IllegalStateException(
                    "Radio button not found: " + buttonText
            );
        }

        if (!(button instanceof JRadioButton)) {
            throw new IllegalStateException(
                    "Component is not a radio button: "
                    + buttonText
            );
        }

        robot.click(button);
        robot.waitForIdle();

        System.out.println(
                "Selected radio button: "
                + buttonText
        );
    }

    public void doubleClickTableEntry(
        String columnName,
        String value) {

        JTable table =
                findVisibleTableWithColumn(
                        mainWindow,
                        columnName
                );

        if (table == null) {
            throw new IllegalStateException(
                    "Visible table with column not found: "
                    + columnName
            );
        }

        int columnIndex =
                findColumnIndex(
                        table,
                        columnName
                );

        int rowIndex = -1;

        for (int row = 0; row < table.getRowCount(); row++) {

            Object cellValue =
                    table.getValueAt(
                            row,
                            columnIndex
                    );

            if (value.equals(
                    String.valueOf(cellValue))) {

                rowIndex = row;
                break;
            }
        }

        if (rowIndex < 0) {
            throw new IllegalStateException(
                    "Table entry not found: " + value
            );
        }

        int finalRowIndex = rowIndex;

        Rectangle cell =
                GuiActionRunner.execute(() -> {

                    Rectangle bounds =
                            table.getCellRect(
                                    finalRowIndex,
                                    columnIndex,
                                    true
                            );

                    table.scrollRectToVisible(bounds);

                    return bounds;
                });

        java.awt.Point point =
                new java.awt.Point(
                        cell.x + cell.width / 2,
                        cell.y + cell.height / 2
                );

        robot.click(table, point);
        robot.click(table, point);

        robot.waitForIdle();

        System.out.println(
                "Double-clicked table entry: "
                + columnName
                + " = "
                + value
        );
    }

    public void setWindowBounds(Window window, int x, int y, int width, int height) {
        GuiActionRunner.execute(() -> {
            if (window instanceof javax.swing.JFrame) {
                javax.swing.JFrame frame = (javax.swing.JFrame) window;
                frame.setExtendedState(javax.swing.JFrame.NORMAL);
            }
            window.setBounds(x, y, width, height);
        });
        System.out.println("Window bounds set to: " + width + "x" + height + " at " + x + "," + y);
    }

    public void setMainWindowBounds( int x,
        int y,
        int width,
        int height) {
        setWindowBounds(getMainWindow(),x, y, width, height);
    }

    public void selectMainNavigation(String itemName) {

        List<JList<?>> lists =
                findAllLists(getMainWindow());

        for (JList<?> list : lists) {

            if (!list.isShowing()) {
                continue;
            }

            ListModel<?> model = list.getModel();

            for (int index = 0;
                index < model.getSize();
                index++) {

                Object item =
                        model.getElementAt(index);

                if (item == null) {
                    continue;
                }

                String itemString =
                        String.valueOf(item);

                if (itemString.contains(
                        "Name=" + itemName + ",")) {

                    System.out.println(
                        "Found navigation item: "
                        + itemName
                        + " at index "
                        + index
                    );

                    JListFixture fixture =
                            new JListFixture(
                                    getRobot(),
                                    list
                            );

                    fixture.selectItem(index);

                    System.out.println(
                        "Selected navigation item: "
                        + itemName
                    );

                    return;
                }
            }
        }

        throw new IllegalStateException(
                "Navigation item not found: "
                + itemName
        );
    }

    public List<JList<?>> findAllLists(Component root) {
        List<JList<?>> result = new ArrayList<>();
        if (root instanceof JList<?>) {
            result.add((JList<?>) root);
        }
        if (root instanceof Container) {
            for (Component child : ((Container) root).getComponents()) {
                result.addAll(findAllLists(child));
            }
        }
        return result;
    }

    public JTree findTree(Component root) {
        if (root instanceof JTree) {
            return (JTree) root;
        }
        if (root instanceof Container) {
            for (Component child : ((Container) root).getComponents()) {
                JTree tree = findTree(child);
                if (tree != null) {
                    return tree;
                }
            }
        }
        return null;
    }

    public JTree findMainTree() {
        JTree tree = findTree(getMainWindow());
        if (tree == null) {
            throw new IllegalStateException("Monitoring tree not found.");
        }
        return tree;
    }

    public void selectTreePath(String... displayNames) {
        selectTreePath(findMainTree(), displayNames);
    }

    public void collapseTreePath(String... displayNames) {
        collapseTreePath(findMainTree(), displayNames);
    }

    public void collapseTreePath(
        JTree tree,
        String... displayNames) {

        TreePath path =
                findTreePath(tree, displayNames);

        System.out.println(
                "Tree path found for collapse: "
                + String.join(" -> ", displayNames)
        );

        GuiActionRunner.execute(() -> {

            tree.collapsePath(path);

            // Optional: collapsed node selected/visible halten
            tree.setSelectionPath(path);
            tree.scrollPathToVisible(path);
        });

        robot.waitForIdle();

        System.out.println(
                "Collapsed tree path: "
                + String.join(" -> ", displayNames)
        );
    }

    public void selectTreePath(JTree tree, String... displayNames) {
        TreePath path = findTreePath(tree, displayNames);
        System.out.println("Tree path found: " + String.join(" -> ", displayNames));
        GuiActionRunner.execute(() -> {
            tree.expandPath(path);
            tree.setSelectionPath(path);
            tree.scrollPathToVisible(path);
        });
        System.out.println("Selected tree path: " + String.join(" -> ", displayNames));
    }

    public TreePath findTreePath(JTree tree, String... displayNames) {
        return GuiActionRunner.execute(() -> {
            TreeModel model = tree.getModel();
            Object root = model.getRoot();
            List<Object> path = new ArrayList<>();
            path.add(root);
            Object currentNode = root;

            for (String displayName : displayNames) {
                Object matchingChild = findDirectChild(tree,model, currentNode, displayName);
                if (matchingChild == null) {
                    throw new IllegalStateException("Tree node not found below "
                            + getDisplayName(currentNode) + ": " + displayName);
                }
                path.add(matchingChild);
                currentNode = matchingChild;
            }
            return new TreePath(path.toArray());
        });
    }

    public void rightClickTreePath(
        String... displayNames) throws Exception {

        JTree tree = findMainTree();

        TreePath path =
                findTreePath(
                        tree,
                        displayNames
                );

        Rectangle bounds =
                GuiActionRunner.execute(() -> {

                    tree.setSelectionPath(path);
                    tree.scrollPathToVisible(path);

                    return tree.getPathBounds(path);
                });

        if (bounds == null) {
            throw new IllegalStateException(
                    "Tree path not visible: "
                    + String.join(" -> ", displayNames)
            );
        }

        java.awt.Point treeLocation =
                tree.getLocationOnScreen();

        int screenX =
                treeLocation.x
                + bounds.x
                + bounds.width / 2;

        int screenY =
                treeLocation.y
                + bounds.y
                + bounds.height / 2;

        java.awt.Robot awtRobot =
                new java.awt.Robot();

        awtRobot.mouseMove(
                screenX,
                screenY
        );

        awtRobot.mousePress(
                java.awt.event.InputEvent.BUTTON3_DOWN_MASK
        );

        awtRobot.mouseRelease(
                java.awt.event.InputEvent.BUTTON3_DOWN_MASK
        );

        robot.waitForIdle();

        System.out.println(
                "Right-clicked tree path: "
                + String.join(" -> ", displayNames)
        );
    }

    public void clickPopupMenuItem(String itemText) {

        JPopupMenu popupMenu =
                findVisiblePopupMenu();

        if (popupMenu == null) {
            throw new IllegalStateException(
                    "No visible popup menu found."
            );
        }

        JMenuItem menuItem =
                findMenuItem(
                        popupMenu,
                        itemText
                );

        if (menuItem == null) {
            throw new IllegalStateException(
                    "Popup menu item not found: "
                    + itemText
            );
        }

        robot.click(menuItem);
        robot.waitForIdle();

        System.out.println(
                "Clicked popup menu item: "
                + itemText
        );
    }

    private JPopupMenu findVisiblePopupMenu() {

        for (Window window : Window.getWindows()) {

            JPopupMenu popup =
                    findVisiblePopupMenu(window);

            if (popup != null) {
                return popup;
            }
        }

        return null;
    }

    private JPopupMenu findVisiblePopupMenu(
        Component root) {

        if (root instanceof JPopupMenu) {

            JPopupMenu popup =
                    (JPopupMenu) root;

            if (popup.isShowing()) {
                return popup;
            }
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                JPopupMenu result =
                        findVisiblePopupMenu(child);

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    private JMenuItem findMenuItem(
        Component root,
        String itemText) {

        if (root instanceof JMenuItem) {

            JMenuItem item =
                    (JMenuItem) root;

            if (itemText.equals(item.getText())
                    && item.isShowing()) {

                return item;
            }
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                JMenuItem result =
                        findMenuItem(
                                child,
                                itemText
                        );

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    public Window findVisibleWindowByClassName(
        String className) {

        for (Window window : Window.getWindows()) {

            if (window.isShowing()
                    && window.getClass()
                            .getName()
                            .equals(className)) {

                return window;
            }
        }

        throw new IllegalStateException(
                "Visible window not found: "
                + className
        );
    }

    public void takeWindowScreenshot(
        Window window,
        String fileName,
        int cropLeft,
        int cropRight,
        int cropTop,
        int cropBottom) throws Exception {

        if (window == null || !window.isShowing()) {
            throw new IllegalStateException(
                    "Window is not available for screenshot."
            );
        }

        Rectangle bounds = window.getBounds();

        Rectangle captureBounds =
                new Rectangle(
                        bounds.x + cropLeft,
                        bounds.y + cropTop,
                        bounds.width - cropLeft - cropRight,
                        bounds.height - cropTop - cropBottom
                );

        BufferedImage image = new java.awt.Robot().createScreenCapture(captureBounds);
        File outputDir = new File("C:\\DirX-Automation\\screenshots");
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }
        File outputFile = new File(outputDir, fileName);
        ImageIO.write(image, "png", outputFile);
        System.out.println("Screenshot saved: " + outputFile.getAbsolutePath());
    }

    private Component findComponentByClassName(
        Component root,
        String className) {

        if (root.getClass().getName().equals(className)) {
            return root;
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                Component result =
                        findComponentByClassName(
                                child,
                                className
                        );

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    private <T extends Component> T findChildByType(
        Component root,
        Class<T> type) {

        if (type.isInstance(root)) {
            return type.cast(root);
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                T result =
                        findChildByType(child, type);

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    private <T> void selectComboBoxItem(
        JComboBox<T> comboBox,
        String expectedValue,
        String controlName) {

        ListCellRenderer<? super T> renderer = comboBox.getRenderer();

        for (int i = 0; i < comboBox.getItemCount(); i++) {
            T item = comboBox.getItemAt(i);
            String displayText = String.valueOf(item);

            if (renderer != null) {
                Component rendered = renderer.getListCellRendererComponent(
                        new JList<T>(),
                        item,
                        i,
                        false,
                        false
                );

                if (rendered instanceof JLabel) {
                    displayText = ((JLabel) rendered).getText();
                }
            }

            if (expectedValue.equals(displayText)
                    || expectedValue.equals(String.valueOf(item))) {
                comboBox.setSelectedItem(item);
                return;
            }
        }

        throw new IllegalStateException(
                controlName + " not found: " + expectedValue
        );
    }

    private String getTreeNodeText(
        JTree tree,
        Object node) {

        TreeCellRenderer renderer =
                tree.getCellRenderer();

        Component component =
                renderer.getTreeCellRendererComponent(
                        tree,
                        node,
                        false,
                        false,
                        true,
                        0,
                        false
                );

        if (component instanceof JLabel) {
            return ((JLabel) component).getText();
        }

        return getDisplayName(node);
    }

    public void selectFirstTreeNode() {

        JTree tree = findMainTree();

        GuiActionRunner.execute(() -> {

            if (tree.getRowCount() == 0) {
                throw new IllegalStateException(
                    "Main tree contains no visible nodes."
                );
            }

            tree.setSelectionRow(0);
            tree.scrollRowToVisible(0);
        });

        robot.waitForIdle();

        System.out.println("Selected first tree node.");
    }

        public void searchDirectoryEntry(
        String attribute,
        String searchType,
        String value,
        String objectClass) {

        Window window = getMainWindow();
        Component attributeContainer = findComponentByClassName(
            window,
            "siemens.DirXjdiscover.api.ldap.beans.JLdapFilterAttribute"
        );
        Component typeContainer = findComponentByClassName(
            window,
            "siemens.DirXjdiscover.api.ldap.beans.JLdapFilterType"
        );
        Component valueContainer = findComponentByClassName(
            window,
            "siemens.DirXjdiscover.api.ldap.beans.JLdapFilterValue"
        );

        if (attributeContainer == null
            || typeContainer == null
            || valueContainer == null) {
            throw new IllegalStateException(
                "Directory search controls not found."
            );
        }

        JComboBox<?> attributeBox = findChildByType(
            attributeContainer,
            JComboBox.class
        );
        JComboBox<?> searchTypeBox = findChildByType(
            typeContainer,
            JComboBox.class
        );
        JTextComponent valueField = findChildByType(
            valueContainer,
            JTextComponent.class
        );

        if (attributeBox == null
            || searchTypeBox == null
            || valueField == null) {
            throw new IllegalStateException(
                "Directory search input controls not found."
            );
        }

        JComboBox<?> objectClassBox = null;
        if (objectClass != null && !objectClass.isBlank()) {
            Component objectClassContainer = findComponentByClassName(
                window,
                "siemens.DirXjdiscover.api.ldap.beans.JLdapFilterObjectClass"
            );

            if (objectClassContainer == null) {
            throw new IllegalStateException(
                "Object Class control not found."
            );
            }

            objectClassBox = findChildByType(
                objectClassContainer,
                JComboBox.class
            );
            if (objectClassBox == null) {
            throw new IllegalStateException(
                "Object Class ComboBox not found."
            );
            }
        }

        JComboBox<?> finalObjectClassBox = objectClassBox;
        GuiActionRunner.execute(() -> {
            selectComboBoxItem(attributeBox, attribute, "Attribute");
            selectComboBoxItem(searchTypeBox, searchType, "Search type");
            if (finalObjectClassBox != null) {
            selectComboBoxItem(
                finalObjectClassBox,
                objectClass,
                "Object Class"
            );
            }
        });

        new JTextComponentFixture(robot, valueField).setText(value);

        clickButton(window, "Search");
        robot.waitForIdle();

        System.out.println(
            "Directory search: "
            + attribute
            + " "
            + searchType
            + " "
            + value
            + (objectClass != null && !objectClass.isBlank()
                ? " | Object Class: " + objectClass
                : "")
        );
        }

    public void selectTabByTitle(String tabTitle) {

        JTabbedPane tabbedPane =
                findTabbedPaneByTitle(
                        getMainWindow(),
                        tabTitle
                );

        if (tabbedPane == null) {
            throw new IllegalStateException(
                    "Tab not found: " + tabTitle
            );
        }

        GuiActionRunner.execute(() -> {

            for (int i = 0; i < tabbedPane.getTabCount(); i++) {

                if (tabTitle.equals(
                        tabbedPane.getTitleAt(i))) {

                    tabbedPane.setSelectedIndex(i);

                    System.out.println(
                            "Selected tab: " + tabTitle
                    );

                    return;
                }
            }
        });

        robot.waitForIdle();
    }

    private JTabbedPane findTabbedPaneByTitle(
        Component root,
        String tabTitle) {

        if (root instanceof JTabbedPane) {

            JTabbedPane tabs =
                    (JTabbedPane) root;

            if (tabs.isShowing()) {

                for (int i = 0; i < tabs.getTabCount(); i++) {

                    if (tabTitle.equals(
                            tabs.getTitleAt(i))) {

                        return tabs;
                    }
                }
            }
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                JTabbedPane result =
                        findTabbedPaneByTitle(
                                child,
                                tabTitle
                        );

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }


    public void selectTableEntry(String columnName, String value) {

        JTable table =
                findVisibleTableWithColumn(
                        getMainWindow(),
                        columnName
                );

        if (table == null) {
            throw new IllegalStateException(
                    "Visible result table with column not found: "
                    + columnName
            );
        }

        int columnIndex = -1;

        for (int column = 0;
            column < table.getColumnCount();
            column++) {

            if (columnName.equals(
                    table.getColumnName(column))) {

                columnIndex = column;
                break;
            }
        }

        if (columnIndex < 0) {
            throw new IllegalStateException(
                    "Column not found: " + columnName
            );
        }

        int rowIndex = -1;

        for (int row = 0; row < table.getRowCount();
            row++) {

            Object cellValue =
                    table.getValueAt(
                            row,
                            columnIndex
                    );

            if (value.equals(
                    String.valueOf(cellValue))) {

                rowIndex = row;
                break;
            }
        }

        if (rowIndex < 0) {
            throw new IllegalStateException(
                    "Search result not found: " + value
            );
        }

        int finalRowIndex = rowIndex;

        GuiActionRunner.execute(() -> {
            table.setRowSelectionInterval(
                    finalRowIndex,
                    finalRowIndex
            );

            Rectangle cell =
                    table.getCellRect(
                            finalRowIndex,
                            0,
                            true
                    );

            table.scrollRectToVisible(cell);
        });

        // Real user interaction so DirX loads the selected entry.
        Rectangle cell =
                GuiActionRunner.execute(() ->
                        table.getCellRect(
                                finalRowIndex,
                                0,
                                true
                        )
                );

        robot.click(
                table,
                new java.awt.Point(
                        cell.x + cell.width / 2,
                        cell.y + cell.height / 2
                )
        );

        System.out.println(
                "Selected search result: "
                + value
        );
    }

    public void editTableValue(
        String lookupColumn,
        String lookupValue,
        String editColumn,
        String newValue) {

        JTable table =
                findVisibleTableWithColumns(
                        getMainWindow(),
                        lookupColumn,
                        editColumn
                );

        if (table == null) {
            throw new IllegalStateException(
                    "Table not found with columns: "
                    + lookupColumn + ", " + editColumn
            );
        }

        int lookupColumnIndex =
                findColumnIndex(table, lookupColumn);

        int editColumnIndex =
                findColumnIndex(table, editColumn);

        int rowIndex = -1;

        for (int row = 0; row < table.getRowCount(); row++) {

            Object value =
                    table.getValueAt(
                            row,
                            lookupColumnIndex
                    );

            if (lookupValue.equals(
                    String.valueOf(value))) {

                rowIndex = row;
                break;
            }
        }

        if (rowIndex < 0) {
            throw new IllegalStateException(
                    "Table entry not found: "
                    + lookupValue
            );
        }

        int finalRowIndex = rowIndex;

        Rectangle cellBounds =
                GuiActionRunner.execute(() -> {

                    Rectangle cell =
                            table.getCellRect(
                                    finalRowIndex,
                                    editColumnIndex,
                                    true
                            );

                    table.scrollRectToVisible(cell);

                    return cell;
                });

        // Double-click the actual value cell
        robot.click(
                table,
                new java.awt.Point(
                        cellBounds.x + cellBounds.width / 2,
                        cellBounds.y + cellBounds.height / 2
                )
        );

        robot.click(
                table,
                new java.awt.Point(
                        cellBounds.x + cellBounds.width / 2,
                        cellBounds.y + cellBounds.height / 2
                )
        );

        // Give the table editor time to appear
        robot.waitForIdle();

        Component editor =
                GuiActionRunner.execute(() ->
                        table.getEditorComponent()
                );

        JTextComponent textEditor =
        findChildByType(
                editor,
                JTextComponent.class
        );

        if (textEditor == null) {
            throw new IllegalStateException(
                    "No text component found inside table editor for: "
                    + lookupValue
            );
        }

        System.out.println(
                "Table text editor found: "
                + textEditor.getClass().getName()
        );

        JTextComponentFixture fixture =
                new JTextComponentFixture(
                        robot,
                        textEditor
                );

        fixture.setText(newValue);

        // Commit the edited cell
        robot.pressAndReleaseKeys(
                KeyEvent.VK_ENTER
        );

        robot.waitForIdle();

        System.out.println(
                "Updated table value: "
                + lookupValue
                + " -> "
                + newValue
        );
    }

    private int findColumnIndex(
        JTable table,
        String columnName) {

        for (int i = 0;
            i < table.getColumnCount();
            i++) {

            if (columnName.equals(
                    table.getColumnName(i))) {

                return i;
            }
        }

        throw new IllegalStateException(
                "Column not found: " + columnName
        );
    }

    private JTable findVisibleTableWithColumns(
        Component root,
        String... columnNames) {

        if (root instanceof JTable) {

            JTable table = (JTable) root;

            if (table.isShowing()) {
                boolean allColumnsFound = true;

                for (String columnName : columnNames) {
                    boolean found = false;

                    for (int i = 0;
                        i < table.getColumnCount();
                        i++) {

                        if (columnName.equals(
                                table.getColumnName(i))) {

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        allColumnsFound = false;
                        break;
                    }
                }

                if (allColumnsFound) {
                    return table;
                }
            }
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {
                JTable result =
                        findVisibleTableWithColumns(
                                child,
                                columnNames
                        );

                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }


    private JTable findVisibleTableWithColumn(
        Component root,
        String columnName) {

        if (root instanceof JTable) {

            JTable table = (JTable) root;

            if (table.isShowing()) {

                for (int column = 0;
                    column < table.getColumnCount();
                    column++) {

                    if (columnName.equals(
                            table.getColumnName(column))) {

                        return table;
                    }
                }
            }
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root)
                            .getComponents()) {

                JTable result =
                        findVisibleTableWithColumn(
                                child,
                                columnName
                        );

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }


    public void clickButton(
        Component root,
        String buttonText) {

        AbstractButton button =
                findButton(root, buttonText);

        if (button == null) {
            throw new IllegalStateException(
                    "Button not found: " + buttonText
            );
        }

        robot.click(button);
        robot.waitForIdle();

        System.out.println(
                "Clicked button: " + buttonText
        );
    }

    public void selectTabByComponentName(String componentName) {

        JTabbedPane tabs =
                findTabbedPaneByTabComponentName(
                        getMainWindow(),
                        componentName
                );

        if (tabs == null) {
            throw new IllegalStateException(
                    "Tab component not found: " + componentName
            );
        }

        GuiActionRunner.execute(() -> {

            for (int i = 0; i < tabs.getTabCount(); i++) {
                Component tabContent =
                        tabs.getComponentAt(i);

                if (componentName.equals(tabContent.getName())) {

                    tabs.setSelectedIndex(i);

                    System.out.println(
                            "Selected tab: "
                            + tabs.getTitleAt(i)
                            + " [" + componentName + "]"
                    );

                    return;
                }
            }
        });
    }

    private JTabbedPane findTabbedPaneByTabComponentName(
        Component root,
        String componentName) {

        if (root instanceof JTabbedPane) {

            JTabbedPane tabs = (JTabbedPane) root;

            for (int i = 0; i < tabs.getTabCount(); i++) {

                Component tabContent =
                        tabs.getComponentAt(i);

                if (componentName.equals(
                        tabContent.getName())) {

                    return tabs;
                }
            }
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                JTabbedPane result =
                        findTabbedPaneByTabComponentName(
                                child,
                                componentName
                        );

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    private Object findDirectChild(
        JTree tree,
        TreeModel model,
        Object parent,
        String expectedDisplayName) {

        int childCount = model.getChildCount(parent);

        for (int index = 0; index < childCount; index++) {

            Object child = model.getChild(parent, index);

            // Existing lookup: preserve working behavior
            if (expectedDisplayName.equals(getDisplayName(child))) {
                return child;
            }

            // Fallback: use the visible text from the tree renderer
            if (expectedDisplayName.equals(getTreeNodeText(tree, child))) {
                return child;
            }
        }

        return null;
    }

    public void clickButtonByTooltip(String tooltip) {

        AbstractButton button = GuiActionRunner.execute(() -> {

            List<AbstractButton> matches = new ArrayList<>();

            findButtonsByTooltip(
                getMainWindow(),
                tooltip,
                matches
            );

            if (matches.size() != 1) {
                throw new IllegalStateException(
                    "Expected exactly one visible button with tooltip '"
                    + tooltip + "', found: " + matches.size()
                );
            }

            return matches.get(0);
        });

        robot.click(button);
        robot.waitForIdle();

        System.out.println("Clicked button: " + tooltip);
    }

    public void resizeDialog(
        String className,
        int width,
        int height,
        int x,
        int y) {

        Window dialog = findVisibleWindowByClassName(className);

        if (dialog == null) {
            throw new IllegalStateException(
                "Dialog not found: " + className
            );
        }

        GuiActionRunner.execute(() -> {
            dialog.setBounds(x, y, width, height);
            dialog.validate();
        });

        robot.waitForIdle();

        System.out.println(
            "Resized dialog: " + className
            + " to " + width + "x" + height
            + " at (" + x + ", " + y + ")"
        );
    }

    private void findButtonsByTooltip(
            Component component,
            String tooltip,
            List<AbstractButton> matches) {

        if (component == null || !component.isShowing()) {
            return;
        }

        if (component instanceof AbstractButton) {
            AbstractButton button = (AbstractButton) component;

            if (tooltip.equals(button.getToolTipText())
                    && button.isEnabled()) {

                matches.add(button);
            }
        }

        if (component instanceof Container) {
            Container container = (Container) component;

            for (Component child : container.getComponents()) {
                findButtonsByTooltip(child, tooltip, matches);
            }
        }
    }


    public String getDisplayName(Object node) {
        if (node == null) {
            return null;
        }
        String value = String.valueOf(node);
        String marker = "displayName=";
        int start = value.indexOf(marker);
        if (start < 0) {
            return value;
        }
        start += marker.length();
        int end = value.indexOf(']', start);
        if (end < 0) {
            end = value.length();
        }
        return value.substring(start, end);
    }

    public JTextComponent findRCodeEditor(Component root) {
        if (root instanceof JTextComponent) {
            JTextComponent textComponent = (JTextComponent) root;
            if (textComponent.getClass().getName().contains("RCodeEditor$RSTAX")) {
                return textComponent;
            }
        }
        if (root instanceof Container) {
            for (Component child : ((Container) root).getComponents()) {
                JTextComponent result = findRCodeEditor(child);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }

    public void searchSchema(
        String schemaElement,
        String searchFor,
        String operator,
        String searchValue) {

        Component searchPanel =
                findComponentByName(
                        mainWindow,
                        "dirxmanagerschemasearch"
                );

        if (searchPanel == null) {
            throw new IllegalStateException(
                    "Schema search panel not found."
            );
        }

        List<JComboBox<?>> comboBoxes =
                findAllComboBoxes(searchPanel);

        if (comboBoxes.size() < 4) {
            throw new IllegalStateException(
                    "Expected at least 4 combo boxes in schema search, "
                    + "but found " + comboBoxes.size()
            );
        }

        JComboBox<?> schemaElementBox =
                comboBoxes.get(0);

        JComboBox<?> searchForBox =
                comboBoxes.get(1);

        JComboBox<?> operatorBox =
                comboBoxes.get(2);

        /*
        * comboBoxes.get(3) is the JHistoryComboBox
        * containing the actual search text field.
        */

        JTextComponent searchField =
                findChildByType(
                        comboBoxes.get(3),
                        JTextComponent.class
                );

        if (searchField == null) {
            throw new IllegalStateException(
                    "Schema search text field not found."
            );
        }

        GuiActionRunner.execute(() -> {
            schemaElementBox.setSelectedItem(schemaElement);
            searchForBox.setSelectedItem(searchFor);
            operatorBox.setSelectedItem(operator);
        });

        JTextComponentFixture searchFixture =
                new JTextComponentFixture(
                        robot,
                        searchField
                );

        searchFixture.setText(searchValue);

        clickButton(
                searchPanel,
                "Search"
        );

        robot.waitForIdle();

        System.out.println(
                "Schema search executed: "
                + schemaElement
                + " | "
                + searchFor
                + " | "
                + operator
                + " | "
                + searchValue
        );
    }

    public Component findComponentByName(
        Component root,
        String componentName) {

        if (root == null) {
            return null;
        }

        if (componentName.equals(root.getName())) {
            return root;
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                Component result =
                        findComponentByName(
                                child,
                                componentName
                        );

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    public void scrollMainTree(int rows) {

        JTree tree = findMainTree();

        GuiActionRunner.execute(() -> {

            JScrollPane scrollPane =
                    (JScrollPane) SwingUtilities.getAncestorOfClass(
                            JScrollPane.class,
                            tree
                    );

            if (scrollPane == null) {
                throw new IllegalStateException(
                        "ScrollPane for main tree not found."
                );
            }

            JScrollBar scrollBar =
                    scrollPane.getVerticalScrollBar();

            int rowHeight = tree.getRowHeight();

            // Fallback if row height is calculated dynamically
            if (rowHeight <= 0) {
                rowHeight = tree.getFontMetrics(
                        tree.getFont()
                ).getHeight();
            }

            int scrollAmount = rows * rowHeight;

            int newValue = Math.max(
                    scrollBar.getMinimum(),
                    Math.min(
                            scrollBar.getMaximum()
                                    - scrollBar.getVisibleAmount(),
                            scrollBar.getValue() + scrollAmount
                    )
            );

            scrollBar.setValue(newValue);
        });

        robot.waitForIdle();

        System.out.println(
                "Scrolled main tree by " + rows + " rows."
        );
    }

    private List<JComboBox<?>> findAllComboBoxes(
        Component root) {

        List<JComboBox<?>> result =
                new ArrayList<>();

        if (root instanceof JComboBox<?>) {
            result.add((JComboBox<?>) root);
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                result.addAll(
                        findAllComboBoxes(child)
                );
            }
        }

        return result;
    }

    public void openSearchBar(JTextComponent rCodeEditor) throws InterruptedException {
        javax.swing.KeyStroke ctrlF = javax.swing.KeyStroke.getKeyStroke(
                KeyEvent.VK_F, KeyEvent.CTRL_DOWN_MASK);
        Component current = rCodeEditor;

        while (current != null) {
            if (current instanceof javax.swing.JComponent) {
                javax.swing.JComponent component = (javax.swing.JComponent) current;
                InputMap inputMap = component.getInputMap(
                        javax.swing.JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
                Object actionKey = inputMap.get(ctrlF);
                if (actionKey != null) {
                    Action action = component.getActionMap().get(actionKey);
                    if (action != null) {
                        System.out.println("Executing search action: " + action.getClass().getName());
                        GuiActionRunner.execute(() -> action.actionPerformed(
                                new ActionEvent(component, ActionEvent.ACTION_PERFORMED, "find")));
                        Thread.sleep(300);
                        return;
                    }
                }
            }
            current = current.getParent();
        }
        throw new IllegalStateException("Search action not found.");
    }

    public void search(String searchText) throws Exception {
        JTextComponent rCodeEditor = findRCodeEditor(getMainWindow());
        if (rCodeEditor == null) {
            throw new IllegalStateException("RCodeEditor text component not found.");
        }

        System.out.println("RCodeEditor text component found: " + rCodeEditor.getClass().getName());
        openSearchBar(rCodeEditor);
        robot.enterText(searchText);
        System.out.println("Search text entered: " + searchText);
        robot.pressAndReleaseKeys(KeyEvent.VK_ENTER);
        Thread.sleep(1000);
    }

    public void takeScreenshot(String fileName) throws Exception {
        takeScreenshot(getMainWindow(), fileName);
    }

    public void takeScreenshot(Window window, String fileName) throws Exception {
        Rectangle bounds = window.getBounds();
        int cropLeft = 7;
        int cropRight = 7;
        int cropTop = 0;
        int cropBottom = 7;

        Rectangle captureBounds = new Rectangle(
                bounds.x + cropLeft,
                bounds.y + cropTop,
                bounds.width - cropLeft - cropRight,
                bounds.height - cropTop - cropBottom
        );

        BufferedImage image = new java.awt.Robot().createScreenCapture(captureBounds);
        File outputDir = new File("C:\\DirX-Automation\\screenshots");
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }
        File outputFile = new File(outputDir, fileName);
        ImageIO.write(image, "png", outputFile);
        System.out.println("Screenshot saved: " + outputFile.getAbsolutePath());
    }

    public void cleanUp() {
        if (robot != null) {
            robot.cleanUp();
        }
    }
}
