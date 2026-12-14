import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class Playtime {
    JScrollPane scrollPane;
    JTable table;
    String connectionUrl = "jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;"
            + "databaseName=Playtime;encrypt=true;trustServerCertificate=true;integratedSecurity=true;";

    public JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("File");
        menu.setMnemonic(KeyEvent.VK_F);
        JMenuItem menuItem = new JMenuItem("Exit", KeyEvent.VK_X);
        menuItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { System.exit(0); }
        });
        menu.add(menuItem);
        menuBar.add(menu);
        menu = new JMenu("Data");
        menu.setMnemonic(KeyEvent.VK_D);
        menuItem = new JMenuItem("Create new", KeyEvent.VK_N);
        menuItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { createNew(); }
        });
        menu.add(menuItem);
        menuItem = new JMenuItem("Delete row", KeyEvent.VK_D);
        menuItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { deleteRow(); }
        });
        menu.add(menuItem);
        menuItem = new JMenuItem("Refresh table", KeyEvent.VK_R);
        menuItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { refreshTable(); }
        });
        menu.add(menuItem);
        menuBar.add(menu);
        return menuBar;
    }

    public Container createContentPane() {
        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.setOpaque(true);
        table = new JTable(selectData());
        table.setPreferredScrollableViewportSize(new Dimension(600, 100));
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);
        scrollPane = new JScrollPane(table);
        contentPane.add(scrollPane, BorderLayout.CENTER);
        return contentPane;
    }

    private TableModel selectData() {
        Vector<String> columnNames = new Vector<>();
        columnNames.add("ID");
        columnNames.add("Title");
        columnNames.add("Developer");
        columnNames.add("Price");
        columnNames.add("Hours Played");
        Vector<Vector<String>> data = new Vector<>();
        try (Connection conn = DriverManager.getConnection(connectionUrl);
             Statement stmt = conn.createStatement();
             ResultSet rset = stmt.executeQuery("select * from dbo.games order by id")) {
            while (rset.next()) {
                int id = rset.getInt("id");
                String title = rset.getString("title");
                String developer = rset.getString("developer");
                double price = rset.getDouble("price");
                int hoursPlayed = rset.getInt("hoursPlayed");
                Vector<String> currentRow = new Vector<>();
                currentRow.add(id + "");
                currentRow.add(title);
                currentRow.add(developer);
                currentRow.add(price + "");
                currentRow.add(hoursPlayed + "");
                data.add(currentRow);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(scrollPane, ex.toString());
        }
        return new DefaultTableModel(data, columnNames) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
    }

    private void refreshTable() {
        table.setModel(selectData());
    }

    private void createNew() {
        JFrame frame = new JFrame("Create new");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel contentPane = new JPanel(new FlowLayout());
        contentPane.add(new JLabel("Title"));
        JTextField tfTitle = new JTextField(20);
        contentPane.add(tfTitle);
        contentPane.add(new JLabel("Developer"));
        JTextField tfDeveloper = new JTextField(20);
        contentPane.add(tfDeveloper);
        contentPane.add(new JLabel("Price"));
        JTextField tfPrice = new JTextField(6);
        contentPane.add(tfPrice);
        contentPane.add(new JLabel("Hours Played"));
        JTextField tfHours = new JTextField(5);
        contentPane.add(tfHours);
        Button bInsert = new Button("Insert");
        bInsert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (insertData(tfTitle.getText(), tfDeveloper.getText(),
                            Float.parseFloat(tfPrice.getText()), Integer.parseInt(tfHours.getText()))) {
                        frame.dispose();
                        refreshTable();
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.toString());
                }
            }
        });
        contentPane.add(bInsert);
        frame.add(contentPane);
        frame.pack();
        frame.setVisible(true);
    }

    private void deleteRow() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(scrollPane, "Select a row first.");
            return;
        }
        int id = Integer.parseInt(table.getModel().getValueAt(table.convertRowIndexToModel(row), 0).toString());
        try (Connection conn = DriverManager.getConnection(connectionUrl);
             PreparedStatement pstmt = conn.prepareStatement("delete from dbo.games where id=?")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(scrollPane, ex.toString());
            return;
        }
        refreshTable();
    }

    private boolean insertData(String title, String developer, float price, int hoursPlayed) {
        if (title.trim().isEmpty() || !Float.isFinite(price) || price < 0 || hoursPlayed < 0) {
            JOptionPane.showMessageDialog(scrollPane, "Enter a title and valid non-negative values.");
            return false;
        }
        String sqlInsert = "insert into dbo.games (title, developer, price, hoursPlayed) values (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(connectionUrl);
             PreparedStatement pstmt = conn.prepareStatement(sqlInsert)) {
            pstmt.setString(1, title);
            pstmt.setString(2, developer);
            pstmt.setFloat(3, price);
            pstmt.setInt(4, hoursPlayed);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(scrollPane, ex.toString());
        }
        return false;
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Playtime - Aleksandra Penkova - FN 24180052");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Playtime demo = new Playtime();
        frame.setJMenuBar(demo.createMenuBar());
        frame.setContentPane(demo.createContentPane());
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() { createAndShowGUI(); }
        });
    }
}
