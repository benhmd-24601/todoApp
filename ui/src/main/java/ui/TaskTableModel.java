package ui;

import core.Task;

import javax.swing.table.AbstractTableModel;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

final class TaskTableModel extends AbstractTableModel {
    private final String[] cols = {"ID", "Title", "Status", "Estimate (min)", "Tags", "Created", "Due", "Completed"};
    private final List<Task> data = new ArrayList<>();
    private final DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE_TIME.withZone(ZoneId.of("UTC"));

    public void setTasks(List<Task> tasks) {
        data.clear();
        data.addAll(tasks);
        fireTableDataChanged();
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return cols.length; }
    @Override public String getColumnName(int c) { return cols[c]; }

    @Override public Object getValueAt(int rowIndex, int columnIndex) {
        Task t = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> t.id().value();
            case 1 -> t.title();
            case 2 -> t.status().name();
            case 3 -> t.plannedEstimateMinutes();
            case 4 -> String.join(",", t.tags());
            case 5 -> t.createdAt() == null ? "" : fmt.format(t.createdAt());
            case 6 -> t.dueAt() == null ? "" : fmt.format(t.dueAt());
            case 7 -> t.completedAt() == null ? "" : fmt.format(t.completedAt());
            default -> "";
        };
    }
}
