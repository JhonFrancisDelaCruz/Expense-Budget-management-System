package view;

import components.*;
import java.awt.CardLayout;

import java.awt.BorderLayout;

public class MainFrame extends javax.swing.JFrame {
    
    private final Sidebar sidebar;
    private final Header header;
    private final Dashboard dashboard;
    private final Transaction transaction;
    private CardLayout cardLayout;

    private javax.swing.JPanel contentPanel;
    
    
public MainFrame() {
    initComponents();

    sidebar = new Sidebar();
    header = new Header();

    dashboard = new Dashboard();
    transaction = new Transaction();

    cardLayout = new CardLayout();
    contentPanel = new javax.swing.JPanel(cardLayout);

    contentPanel.add(dashboard, "Dashboard");
    contentPanel.add(transaction, "Transaction");

    sidebar.getDashboardButton().addActionListener(e ->
        cardLayout.show(contentPanel, "Dashboard")
    );

    sidebar.getTransactionsButton().addActionListener(e ->
        cardLayout.show(contentPanel, "Transaction")
    );

    mainPanel.setLayout(new BorderLayout());

    mainPanel.add(header, BorderLayout.NORTH);
    mainPanel.add(sidebar, BorderLayout.WEST);
    mainPanel.add(contentPanel, BorderLayout.CENTER);

    cardLayout.show(contentPanel, "Dashboard");

    setResizable(true);
    setSize(1280, 800);
    setMinimumSize(new java.awt.Dimension(900, 600));
    setLocationRelativeTo(null);

    revalidate();
    repaint();
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        mainPanel.setBackground(new java.awt.Color(204, 204, 204));

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1280, Short.MAX_VALUE)
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel mainPanel;
    // End of variables declaration//GEN-END:variables
}
