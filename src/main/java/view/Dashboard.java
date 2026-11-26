package view;

import components.Card;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Color;

public class Dashboard extends javax.swing.JPanel {

    public Dashboard() {
    initComponents();

    setBackground(new Color(245, 246, 250));
    setLayout(new BorderLayout(0, 15));

    // 1. Cards container
    javax.swing.JPanel cardsPanel = new javax.swing.JPanel(
        new FlowLayout(FlowLayout.LEFT, 15, 10)
    );

    cardsPanel.setBackground(new Color(245, 246, 250));

    cardsPanel.add(new Card(
        "Total Balance", "₱148,560.00",
        "12.4% vs last month"
    ));

    cardsPanel.add(new Card(
        "Total Income", "₱85,000.00",
        "8.2% vs last month"
    ));

    cardsPanel.add(new Card(
        "Total Expenses", "₱35,000.00",
        "5.1% vs last month"
    ));

    cardsPanel.add(new Card(
        "Total Savings", "₱50,000.00",
        "10.5% vs last month"
    ));

    // 2. Main dashboard content
    javax.swing.JPanel contentPanel = new javax.swing.JPanel();

    contentPanel.setLayout(
        new javax.swing.BoxLayout(
            contentPanel, javax.swing.BoxLayout.Y_AXIS
        )
    );

    contentPanel.setBackground(new Color(245, 246, 250));

    // Set component sizes
    jPanel1.setPreferredSize(new java.awt.Dimension(1000, 220));
    jScrollPane1.setPreferredSize(new java.awt.Dimension(1000, 250));

    // Add existing components
    contentPanel.add(jPanel1);
    contentPanel.add(javax.swing.Box.createVerticalStrut(15));
    contentPanel.add(jScrollPane1);

    // 3. Reorganize dashboard
    removeAll();

    add(cardsPanel, BorderLayout.NORTH);
    add(contentPanel, BorderLayout.CENTER);

    revalidate();
    repaint();
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        incomeProgressBar = new javax.swing.JProgressBar();
        jLabel4 = new javax.swing.JLabel();
        ExpenseProgressBar = new javax.swing.JProgressBar();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        RecentExpense = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(1072, 800));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 0, 1, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Income vs Expenses");

        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Monthly overview");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel3.setText("Income");

        incomeProgressBar.setForeground(new java.awt.Color(0, 204, 51));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel4.setText("Expenses");

        ExpenseProgressBar.setForeground(new java.awt.Color(204, 51, 0));

        jLabel5.setText("november");

        RecentExpense.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Date", "Description", "Category", "Amount"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(RecentExpense);
        if (RecentExpense.getColumnModel().getColumnCount() > 0) {
            RecentExpense.getColumnModel().getColumn(0).setPreferredWidth(50);
            RecentExpense.getColumnModel().getColumn(2).setResizable(false);
            RecentExpense.getColumnModel().getColumn(2).setPreferredWidth(70);
            RecentExpense.getColumnModel().getColumn(3).setResizable(false);
            RecentExpense.getColumnModel().getColumn(3).setPreferredWidth(50);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 860, Short.MAX_VALUE)
                        .addComponent(jLabel5))
                    .addComponent(jLabel1)
                    .addComponent(incomeProgressBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ExpenseProgressBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(30, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(32, 32, 32)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1008, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(32, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(incomeProgressBar, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ExpenseProgressBar, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(293, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(164, 164, 164)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(176, 176, 176)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar ExpenseProgressBar;
    private javax.swing.JTable RecentExpense;
    private javax.swing.JProgressBar incomeProgressBar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
