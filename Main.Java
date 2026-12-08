
import javax.swing.SwingUtilities;
import view.Dashboard;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Dashboard dashboard = new Dashboard();
            dashboard.setVisible(true);
        });

    }
}
