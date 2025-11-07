import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class IntegralTables extends JFrame {

    // Funkcija f(x) = ln(x) / (e^x * sin(x))
    private static double f(double x) {
        return Math.log(x) / (Math.exp(x) * Math.sin(x));
    }

    // Lentelės modelio generavimas
    private static DefaultTableModel generateTableModel(int N) {
        String[] columns = {"i", "xᵢ", "ln(xᵢ)", "eˣ", "sin(xᵢ)", "f(xᵢ)"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        double a = 0.5;
        double b = 1.0;
        double h = (b - a) / N;

        for (int i = 0; i <= N; i++) {
            double x = a + i * h;
            double ln = Math.log(x);
            double ex = Math.exp(x);
            double sin = Math.sin(x);
            double fx = f(x);

            Object[] row = {
                    i,
                    String.format("%.6f", x),
                    String.format("%.6f", ln),
                    String.format("%.6f", ex),
                    String.format("%.6f", sin),
                    String.format("%.10f", fx)
            };
            model.addRow(row);
        }
        return model;
    }

    public IntegralTables() {
        setTitle("Integral Function Tables – f(x) = ln(x)/(e^x*sin(x))");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 500);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        // Lentelė N=8
        JTable table8 = new JTable(generateTableModel(8));
        table8.setFont(new Font("Consolas", Font.PLAIN, 12));
        table8.setRowHeight(22);
        JScrollPane scroll8 = new JScrollPane(table8);
        tabs.addTab("N = 8", scroll8);

        // Lentelė N=16
        JTable table16 = new JTable(generateTableModel(16));
        table16.setFont(new Font("Consolas", Font.PLAIN, 12));
        table16.setRowHeight(22);
        JScrollPane scroll16 = new JScrollPane(table16);
        tabs.addTab("N = 16", scroll16);

        add(tabs);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new IntegralTables().setVisible(true));
    }
}
