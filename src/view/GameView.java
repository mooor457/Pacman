package view;

import model.ScoreEntry;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class GameView extends JFrame {
    private final GamePanel gamePanel;
    private final JMenuItem scoreboardItem;

    public GameView(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
        this.scoreboardItem = new JMenuItem("Scoreboard");

        setTitle("Pac-Man");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setJMenuBar(createMenuBar());

        getContentPane().setBackground(Color.BLACK);
        add(gamePanel);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu databaseMenu = new JMenu("Adatbázis");
        databaseMenu.add(scoreboardItem);
        menuBar.add(databaseMenu);
        return menuBar;
    }

    public void addScoreboardListener(ActionListener listener) {
        scoreboardItem.addActionListener(listener);
    }

    public void bindKey(String key, Runnable action) {
        gamePanel.bindKey(key, action);
    }

    public void refresh() {
        gamePanel.repaint();
    }

    public String askPlayerName() {
        return JOptionPane.showInputDialog(this, "Add meg a neved:", "Játék vége", JOptionPane.QUESTION_MESSAGE);
    }

    public void showGameOver(int score, boolean won) {
        String message = (won ? "Gratulálok, nyertél!" : "Game Over!") + " Pontszám: " + score;
        JOptionPane.showMessageDialog(this, message, "Játék vége", JOptionPane.INFORMATION_MESSAGE);
    }

    public void showScoreboard(List<ScoreEntry> scores) {
        if (scores.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Még nincs mentett eredmény.", "Scoreboard",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        DefaultTableModel tableModel = new DefaultTableModel(new Object[]{"#", "Név", "Pontszám"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (int i = 0; i < scores.size(); i++) {
            ScoreEntry entry = scores.get(i);
            tableModel.addRow(new Object[]{i + 1, entry.playerName(), entry.score()});
        }

        JTable table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setRowSelectionAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer centered = new DefaultTableCellRenderer();
        centered.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centered);
        table.getColumnModel().getColumn(2).setCellRenderer(centered);
        table.getColumnModel().getColumn(0).setMaxWidth(40);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(320, table.getRowHeight() * (scores.size() + 1) + 8));

        JDialog dialog = new JDialog(this, "Scoreboard – Top 10", true);
        JButton closeButton = new JButton("Bezár");
        closeButton.addActionListener(e -> dialog.dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(closeButton);

        dialog.setLayout(new BorderLayout());
        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.getRootPane().setDefaultButton(closeButton);
        dialog.pack();
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}
