
package components;

import java.awt.Component;
import java.awt.FlowLayout;
import javax.swing.*;
import javax.swing.table.TableCellEditor;
import javax.swing.table.DefaultTableModel;

public class ActionButtonEditor extends AbstractCellEditor
        implements TableCellEditor {

    private JPanel panel;
    private JButton editButton;
    private JButton deleteButton;

    private JTable table;

    public ActionButtonEditor(JTable table) {
        this.table = table;

        panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));

        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        panel.add(editButton);
        panel.add(deleteButton);

        editButton.addActionListener(e -> {
            int row = table.getEditingRow();

            if (row != -1) {
                JOptionPane.showMessageDialog(
                    table,
                    "Edit transaction at row " + (row + 1)
                );
            }

            fireEditingStopped();
        });

        deleteButton.addActionListener(e -> {
            int row = table.getEditingRow();

            if (row != -1) {
                int confirm = JOptionPane.showConfirmDialog(
                    table,
                    "Are you sure you want to delete this transaction?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    ((DefaultTableModel) table.getModel())
                        .removeRow(table.convertRowIndexToModel(row));
                }
            }

            fireEditingStopped();
        });
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table, Object value, boolean isSelected,
            int row, int column) {

        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return null;
    }
}
