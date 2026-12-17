import org.assertj.swing.edt.GuiActionRunner;
import org.junit.Ignore;
import org.junit.Test;

import javax.swing.AbstractButton;
import javax.swing.InputMap;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollBar;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTree;
import javax.swing.KeyStroke;
import javax.swing.ListModel;
import javax.swing.text.JTextComponent;
import javax.swing.tree.TreeModel;
import java.awt.Component;
import java.awt.Container;
import java.awt.Window;
import java.util.ArrayList;
import java.util.List;

public class DirectoryManagerDebug {

    @Ignore("Diagnostic test; run only when investigating the Directory Manager UI")
    @Test
    public void printVisibleWindows() {
        for (Window window : Window.getWindows()) {
            if (window.isVisible()) {
                System.out.println("Window: " + window.getClass().getName()
                        + " | Name: " + window.getName());
            }
        }
    }

    public static void printComponentHierarchy(Component component) {
        printComponentHierarchy(component, 0);
    }

    private static void printComponentHierarchy(Component component, int level) {
        String indent = "  ".repeat(level);
        String text = "";
        if (component instanceof JLabel) {
            text = ((JLabel) component).getText();
        } else if (component instanceof AbstractButton) {
            text = ((AbstractButton) component).getText();
        } else if (component instanceof JTextComponent) {
            text = ((JTextComponent) component).getText();
        }

        System.out.println(indent + component.getClass().getName()
                + " | Name: " + component.getName()
                + (text != null && !text.isEmpty() ? " | Text: " + text : ""));

        if (component instanceof Container) {
            for (Component child : ((Container) component).getComponents()) {
                printComponentHierarchy(child, level + 1);
            }
        }
    }

    public static void printRelevantComponents(Component component) {
        printRelevantComponents(component, 0);
    }

    private static void printRelevantComponents(Component component, int level) {
        if (!component.isShowing()) {
            return;
        }

        boolean relevant = component instanceof JTextComponent
                || component instanceof AbstractButton
                || component instanceof javax.swing.JScrollPane
                || component instanceof JScrollBar
                || component instanceof JLabel;

        if (relevant) {
            StringBuilder details = new StringBuilder()
                    .append(component.getClass().getName())
                    .append(" | Name: ").append(component.getName());

            if (component instanceof JTextComponent) {
                JTextComponent textComponent = (JTextComponent) component;
                String text = textComponent.getText();
                details.append(" | Editable: ").append(textComponent.isEditable())
                        .append(" | Text length: ").append(text == null ? 0 : text.length());
                if (text != null && !text.isEmpty()) {
                    String preview = text.replace("\r", "\\r").replace("\n", "\\n");
                    if (preview.length() > 150) {
                        preview = preview.substring(0, 150) + "...";
                    }
                    details.append(" | Text: ").append(preview);
                }
            }
            if (component instanceof AbstractButton) {
                AbstractButton button = (AbstractButton) component;
                details.append(" | Button text: ").append(button.getText());
            }
            if (component instanceof JLabel) {
                JLabel label = (JLabel) component;
                details.append(" | Label text: ").append(label.getText());
            }
            if (component instanceof JScrollBar) {
                JScrollBar scrollBar = (JScrollBar) component;
                details.append(" | Orientation: ")
                        .append(scrollBar.getOrientation() == JScrollBar.VERTICAL
                                ? "VERTICAL" : "HORIZONTAL")
                        .append(" | Value: ").append(scrollBar.getValue())
                        .append(" | Min: ").append(scrollBar.getMinimum())
                        .append(" | Max: ").append(scrollBar.getMaximum())
                        .append(" | Visible amount: ").append(scrollBar.getVisibleAmount());
            }

            System.out.println("  ".repeat(level) + details);
        }

        if (component instanceof Container) {
            for (Component child : ((Container) component).getComponents()) {
                printRelevantComponents(child, level + 1);
            }
        }
    }

    public static void printTabbedPanes(Component root) {

       if (root instanceof JTabbedPane) {

            JTabbedPane tabs = (JTabbedPane) root;

            System.out.println();
            System.out.println(
                "JTabbedPane"
                + " | Name: " + tabs.getName()
                + " | Class: " + tabs.getClass().getName()
                + " | Visible: " + tabs.isShowing()
                + " | Tabs: " + tabs.getTabCount()
            );

            for (int i = 0; i < tabs.getTabCount(); i++) {

                Component tabComponent =
                        tabs.getComponentAt(i);

                System.out.println(
                    "  [" + i + "] "
                    + tabs.getTitleAt(i)
                    + " | Component: "
                    + tabComponent.getClass().getName()
                    + " | Name: "
                    + tabComponent.getName()
                );
            }
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                printTabbedPanes(child);
            }
        }
    }

    public static void printTables(Component root) {

        if (root instanceof JTable) {

            JTable table = (JTable) root;

            System.out.println(
                "JTable"
                + " | Class: " + table.getClass().getName()
                + " | Name: " + table.getName()
                + " | Visible: " + table.isShowing()
                + " | Rows: " + table.getRowCount()
                + " | Columns: " + table.getColumnCount()
            );

            for (int column = 0;
                column < table.getColumnCount();
                column++) {

                System.out.println(
                    "  Column [" + column + "]: "
                    + table.getColumnName(column)
                );
            }

            for (int row = 0;
                row < table.getRowCount();
                row++) {

                System.out.print(
                    "  Row [" + row + "]: "
                );

                for (int column = 0;
                    column < table.getColumnCount();
                    column++) {

                    System.out.print(
                        table.getValueAt(row, column)
                        + " | "
                    );
                }

                System.out.println();
            }
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                printTables(child);
            }
        }
    }

    public static void printListContents(Component root) {

        List<JList<?>> lists = findAllLists(root);

        System.out.println();
        System.out.println("=== LIST CONTENTS ===");

        for (int listIndex = 0;
            listIndex < lists.size();
            listIndex++) {

            JList<?> list = lists.get(listIndex);

            if (!list.isShowing()) {
                continue;
            }

            ListModel<?> model = list.getModel();

            System.out.println(
                "List " + listIndex
                + " | Class: " + list.getClass().getName()
                + " | Items: " + model.getSize()
            );

            for (int itemIndex = 0;
                itemIndex < model.getSize();
                itemIndex++) {

                Object item = model.getElementAt(itemIndex);

                System.out.println(
                    "  [" + itemIndex + "] "
                    + String.valueOf(item)
                );
            }
        }

        System.out.println("=====================");
    }

    private static List<JList<?>> findAllLists(Component root) {

        List<JList<?>> lists = new ArrayList<>();

        if (root instanceof JList<?>) {
            lists.add((JList<?>) root);
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                lists.addAll(
                    findAllLists(child)
                );
            }
        }

        return lists;
    }

    public static void printLdapFilterComponents(Component root) {

        String className = root.getClass().getName();

        if (className.contains("JLdapFilter")) {

            System.out.println(
                    className
                    + " | Name: "
                    + root.getName()
                    + " | Visible: "
                    + root.isShowing()
            );

            printChildren(root, 1);
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                printLdapFilterComponents(child);
            }
        }
    }

    private static void printChildren(
            Component component,
            int level) {

        if (!(component instanceof Container)) {
            return;
        }

        String indent = "  ".repeat(level);

        for (Component child :
                ((Container) component).getComponents()) {

            System.out.println(
                    indent
                    + child.getClass().getName()
                    + " | Name: "
                    + child.getName()
            );

            printChildren(
                    child,
                    level + 1
            );
        }
    }


    public static Component findByName(
        Component root,
        String name) {

        if (name.equals(root.getName())) {
            return root;
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                Component result =
                        findByName(child, name);

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    public static void printSearchComponents(Component root) {

        if (root instanceof JTextComponent
                || root instanceof JComboBox
                || root instanceof AbstractButton
                || root instanceof JLabel) {

            String text = "";

            if (root instanceof JTextComponent) {
                text = ((JTextComponent) root).getText();
            }
            else if (root instanceof AbstractButton) {
                text = ((AbstractButton) root).getText();
            }
            else if (root instanceof JLabel) {
                text = ((JLabel) root).getText();
            }

            System.out.println(
                root.getClass().getName()
                + " | Name: " + root.getName()
                + " | Text: " + text
            );
        }

        if (root instanceof Container) {

            for (Component child :
                    ((Container) root).getComponents()) {

                printSearchComponents(child);
            }
        }
    }

    public static void printComponentTree(
        Component component,
        int level) {

        String indent = "  ".repeat(level);

        String text = "";

        if (component instanceof JLabel) {
            text = ((JLabel) component).getText();

        } else if (component instanceof AbstractButton) {
            text = ((AbstractButton) component).getText();

        } else if (component instanceof JTextComponent) {
            text = ((JTextComponent) component).getText();
        }

        System.out.println(
            indent
            + component.getClass().getName()
            + " | Name: "
            + component.getName()
            + (text != null && !text.isEmpty()
                ? " | Text: " + text
                : "")
        );

        if (component instanceof Container) {

            for (Component child :
                    ((Container) component).getComponents()) {

                printComponentTree(
                    child,
                    level + 1
                );
            }
        }
    }

    public static void printTreeContents(JTree tree) {

        GuiActionRunner.execute(() -> {

            System.out.println("=== TREE CONTENTS ===");

            TreeModel model = tree.getModel();

            printTreeNode(
                model,
                model.getRoot(),
                0
            );

            System.out.println("=====================");
        });
    }

    private static void printTreeNode(TreeModel model, Object node, int level) {
        System.out.println("  ".repeat(level) + String.valueOf(node)
                + " | Class: " + node.getClass().getName());
        for (int index = 0; index < model.getChildCount(node); index++) {
            printTreeNode(model, model.getChild(node, index), level + 1);
        }
    }

    public static void printButtons(Component component) {

        GuiActionRunner.execute(() -> {
            printButtonsRecursive(component);
        });
    }

    private static void printButtonsRecursive(Component component) {

        if (component == null) {
            return;
        }

        if (component instanceof AbstractButton) {
            AbstractButton button = (AbstractButton) component;

            System.out.println(
                "Button:"
                + " class=" + button.getClass().getName()
                + " | name=" + button.getName()
                + " | text=" + button.getText()
                + " | tooltip=" + button.getToolTipText()
                + " | actionCommand=" + button.getActionCommand()
                + " | enabled=" + button.isEnabled()
            );
        }

        if (component instanceof Container) {
            Container container = (Container) component;
            for (Component child : container.getComponents()) {
                printButtonsRecursive(child);
            }
        }
    }

    public static void printKeyBindings(Component root) {
        if (root instanceof JComponent) {
            JComponent component = (JComponent) root;
            for (int condition : new int[]{
                    JComponent.WHEN_FOCUSED,
                    JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT,
                    JComponent.WHEN_IN_FOCUSED_WINDOW}) {
                InputMap inputMap = component.getInputMap(condition);
                KeyStroke[] strokes = inputMap.allKeys();
                if (strokes == null) {
                    continue;
                }
                for (KeyStroke stroke : strokes) {
                    System.out.println(component.getClass().getName()
                            + " | " + stroke
                            + " | Action: " + inputMap.get(stroke));
                }
            }
        }
        if (root instanceof Container) {
            for (Component child : ((Container) root).getComponents()) {
                printKeyBindings(child);
            }
        }
    }
}
