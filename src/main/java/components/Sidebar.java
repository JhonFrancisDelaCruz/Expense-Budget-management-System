
package components;

public class Sidebar extends javax.swing.JPanel {

    public Sidebar() {
        initComponents();
    }
    
    // Button getters
    public javax.swing.JButton getDashboardButton() {
        return Dashboard;
    }

    public javax.swing.JButton getTransactionsButton() {
        return Transactions;
    }

    public javax.swing.JButton getBudgetSavingsButton() {
        return BudgetSavings;
    }

    public javax.swing.JButton getReportsButton() {
        return Reports;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Dashboard = new javax.swing.JButton();
        Transactions = new javax.swing.JButton();
        BudgetSavings = new javax.swing.JButton();
        Reports = new javax.swing.JButton();
        Logout = new javax.swing.JButton();

        setBackground(new java.awt.Color(102, 102, 102));

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));
        jPanel1.setLayout(new java.awt.GridLayout(5, 1, 0, 2));

        Dashboard.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Dashboard.setForeground(new java.awt.Color(51, 51, 51));
        Dashboard.setText("Dashboard");
        Dashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Dashboard.addActionListener(this::DashboardActionPerformed);
        jPanel1.add(Dashboard);

        Transactions.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Transactions.setForeground(new java.awt.Color(51, 51, 51));
        Transactions.setText("Transactions");
        Transactions.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Transactions.addActionListener(this::TransactionsActionPerformed);
        jPanel1.add(Transactions);

        BudgetSavings.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BudgetSavings.setForeground(new java.awt.Color(51, 51, 51));
        BudgetSavings.setText("Budget & Savings");
        BudgetSavings.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BudgetSavings.addActionListener(this::BudgetSavingsActionPerformed);
        jPanel1.add(BudgetSavings);

        Reports.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Reports.setForeground(new java.awt.Color(51, 51, 51));
        Reports.setText("Reports");
        Reports.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Reports.addActionListener(this::ReportsActionPerformed);
        jPanel1.add(Reports);

        Logout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Logout.setForeground(new java.awt.Color(51, 51, 51));
        Logout.setText("Logout");
        Logout.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Logout.addActionListener(this::LogoutActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Logout, javax.swing.GroupLayout.DEFAULT_SIZE, 198, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 354, Short.MAX_VALUE)
                .addComponent(Logout, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void TransactionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TransactionsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TransactionsActionPerformed

    private void DashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DashboardActionPerformed

    }//GEN-LAST:event_DashboardActionPerformed

    private void BudgetSavingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BudgetSavingsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BudgetSavingsActionPerformed

    private void ReportsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ReportsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ReportsActionPerformed

    private void LogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LogoutActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BudgetSavings;
    private javax.swing.JButton Dashboard;
    private javax.swing.JButton Logout;
    private javax.swing.JButton Reports;
    private javax.swing.JButton Transactions;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
