package ui;

import adapters.memory.TaskRepoMemory;
import adapters.memory.TimeEntryRepoMemory;
import adapters.memory.TimerSessionRepoMemory;
import adapters.system.SysClock;
import adapters.system.UuidGen;
import com.formdev.flatlaf.FlatLightLaf;
import core.Task;
import core.TimeEntry;
import core.TimerSession;
import usecase.*;
import usecase.dto.TaskDto;

import javax.swing.*;
import java.awt.*;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Set;

public final class Main {

    // Use-cases and adapters
    private final TaskRepoMemory tasks = new TaskRepoMemory();
    private final TimeEntryRepoMemory entries = new TimeEntryRepoMemory();
    private final TimerSessionRepoMemory timers = new TimerSessionRepoMemory();
    private final SysClock clock = new SysClock();
    private final UuidGen ids = new UuidGen();

    private final CreateTask createTask = new CreateTask(tasks, ids, clock);
    private final StartTimer startTimer = new StartTimer(tasks, timers, clock);
    private final StopTimer stopTimer = new StopTimer(timers, entries, clock);
    private final AddManualTime addManual = new AddManualTime(entries);
    private final CompleteTask completeTask = new CompleteTask(tasks, clock);
    // UI bits
    private JFrame frame;
    private JTable table;
    private TaskTableModel tableModel;
    private SidebarForm sidebarForm;
    private Toolbar toolbar;
    private TimerBar timerBar;

    public static void main(String[] args) {
        // Non-default, modern look & feel
        FlatLightLaf.setup();
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        SwingUtilities.invokeLater(() -> new Main().init());
    }

    private void init() {
        frame = new JFrame("Time Manager");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(0, 0));

        // Top toolbar
// replace the old toolbar line:
        toolbar = new Toolbar(e -> onStart(), e -> onStop(), e -> onLog(), e -> onReportToday(), e -> onComplete());
        frame.add(toolbar, BorderLayout.NORTH);

        // Center: table
        tableModel = new TaskTableModel();
        table = new JTable(tableModel);
        table.setRowHeight(26);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);

        var centerScroll = new JScrollPane(table);
        centerScroll.setBorder(BorderFactory.createEmptyBorder());
        frame.add(centerScroll, BorderLayout.CENTER);

        // Left sidebar
        sidebarForm = new SidebarForm((title, estimate) -> {
            TaskDto dto = createTask.handle(new CreateTask.Command(title, "", estimate, Set.of()));
            refreshTable();
            selectTaskId(dto.id());
        });
        frame.add(sidebarForm, BorderLayout.WEST);

        // Bottom: live timer bar
        timerBar = new TimerBar(() -> timers.getActive().map(TimerSession::start).orElse(null));
        frame.add(timerBar, BorderLayout.SOUTH);

        refreshTable();

        frame.setSize(1080, 640);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void onStart() {
        String id = selectedTaskId();
        if (id == null) {
            JOptionPane.showMessageDialog(frame, "Select a task first.");
            return;
        }
        try {
            startTimer.handle(new StartTimer.Command(id));
            refreshTable();
            timerBar.refreshNow();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
        }
    }

    private void onStop() {
        try {
            TimeEntry entry = stopTimer.handle();
            JOptionPane.showMessageDialog(frame,
                    "Stopped timer for " + entry.taskId().value() +
                            "\nDuration: " + entry.duration().toMinutes() + " min");
            refreshTable();
            selectTaskId(entry.taskId().value());
            timerBar.refreshNow();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
        }
    }

    private void onLog() {
        String id = selectedTaskId();
        if (id == null) {
            JOptionPane.showMessageDialog(frame, "Select a task first.");
            return;
        }
        var dlg = new LogTimeDialog(frame, id);
        dlg.setVisible(true);
        if (dlg.isOk()) {
            try {
                Instant s = Instant.parse(dlg.getStartIso());
                Instant t = Instant.parse(dlg.getEndIso());
                addManual.handle(new AddManualTime.Command(id, s, t));
                JOptionPane.showMessageDialog(frame, "Manual time logged.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        }
    }

    private void onReportToday() {
        // simple inline report in a dialog
        var from = Instant.now().atZone(ZoneId.of("UTC")).toLocalDate().atStartOfDay(ZoneId.of("UTC")).toInstant();
        var to = from.plusSeconds(24 * 3600);
        var list = entries.findBetween(from, to);

        var sb = new StringBuilder();
        sb.append("Today (UTC):\n\n");
        list.stream()
                .collect(java.util.stream.Collectors.groupingBy(TimeEntry::taskId))
                .forEach((taskId, es) -> {
                    long mins = es.stream().map(e -> e.duration().toMinutes()).reduce(0L, Long::sum);
                    Task task = tasks.findById(taskId).orElse(null);
                    String title = task != null ? task.title() : "(unknown)";
                    sb.append(title).append("  [").append(taskId.value()).append("]  → ").append(mins).append(" min\n");
                });

        if (list.isEmpty()) sb.append("(No entries.)");

        JTextArea area = new JTextArea(sb.toString(), 20, 60);
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JOptionPane.showMessageDialog(frame, new JScrollPane(area), "Today's Report", JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshTable() {
        java.util.List<Task> all = tasks.findAll();
        tableModel.setTasks(all);
    }

    private String selectedTaskId() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        int modelRow = table.convertRowIndexToModel(row);
        return (String) tableModel.getValueAt(modelRow, 0);
    }

    private void selectTaskId(String id) {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (id.equals(tableModel.getValueAt(i, 0))) {
                int viewRow = table.convertRowIndexToView(i);
                table.getSelectionModel().setSelectionInterval(viewRow, viewRow);
                table.scrollRectToVisible(table.getCellRect(viewRow, 0, true));
                return;
            }
        }
    }
    private void onComplete() {
        String id = selectedTaskId();
        if (id == null) {
            JOptionPane.showMessageDialog(frame, "Select a task first.");
            return;
        }
        // Safety: if a timer is running, offer to stop it before completing
        try {
            var active = timers.getActive();
            if (active.isPresent()) {
                int ans = JOptionPane.showConfirmDialog(frame,
                        "A timer is running. Stop it and complete the task?",
                        "Confirm", JOptionPane.YES_NO_OPTION);
                if (ans == JOptionPane.YES_OPTION) {
                    stopTimer.handle();
                } else {
                    return;
                }
            }
            completeTask.handle(new CompleteTask.Command(id));
            refreshTable();
            selectTaskId(id);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
        }
    }

}
