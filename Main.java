// Entry point for Whale Base
// updated to have GUI
public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() ->
                new WhaleBaseGUI().setVisible(true)
        );
    }
}
