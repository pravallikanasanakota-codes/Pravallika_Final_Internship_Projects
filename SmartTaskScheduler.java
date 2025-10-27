
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;

public class SmartTaskScheduler extends Application {

    private TaskManager taskManager = new TaskManager();
    private TableView<Task> table = new TableView<>();
    private ObservableList<Task> taskList = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Pravallika's smart planner");

        TableColumn<Task, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));

        TableColumn<Task, String> priorityCol = new TableColumn<>("Priority");
        priorityCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPriority()));

        TableColumn<Task, String> deadlineCol = new TableColumn<>("Deadline");
        deadlineCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDeadline()));

        table.getColumns().addAll(titleCol, priorityCol, deadlineCol);
        table.setItems(taskList);

        Button addBtn = new Button("Add Task");
        Button delBtn = new Button("Delete Task");
        Button sortBtn = new Button("Sort by Priority");

        addBtn.setOnAction(e -> addTaskDialog());
        delBtn.setOnAction(e -> deleteSelectedTask());
        sortBtn.setOnAction(e -> sortTasksByPriority());

        HBox controls = new HBox(10, addBtn, delBtn, sortBtn);
        controls.setPadding(new Insets(10));

        VBox layout = new VBox(10, table, controls);
        layout.setPadding(new Insets(10));

        Scene scene = new Scene(layout, 600, 400);
        stage.setScene(scene);
        stage.show();
    }

    private void addTaskDialog() {
        Dialog<Task> dialog = new Dialog<>();
        dialog.setTitle("Add New Task");

        Label titleLabel = new Label("Title:");
        TextField titleField = new TextField();

        Label priorityLabel = new Label("Priority:");
        ComboBox<String> priorityBox = new ComboBox<>();
        priorityBox.getItems().addAll("High", "Medium", "Low");
        priorityBox.setValue("Medium");

        Label dateLabel = new Label("Deadline:");
        DatePicker datePicker = new DatePicker(LocalDate.now());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.add(titleLabel, 0, 0);
        grid.add(titleField, 1, 0);
        grid.add(priorityLabel, 0, 1);
        grid.add(priorityBox, 1, 1);
        grid.add(dateLabel, 0, 2);
        grid.add(datePicker, 1, 2);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(button -> {
            if (button == ButtonType.OK) {
                String title = titleField.getText();
                String priority = priorityBox.getValue();
                String deadline = datePicker.getValue().toString();
                return new Task(title, priority, deadline);
            }
            return null;
        });

        dialog.showAndWait().ifPresent(task -> {
            taskManager.addTask(task);
            taskList.add(task);
        });
    }

    private void deleteSelectedTask() {
        Task selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            taskManager.deleteTask(selected);
            taskList.remove(selected);
        } else {
            showAlert("Please select a task to delete.");
        }
    }

    private void sortTasksByPriority() {
        FXCollections.sort(taskList, (t1, t2) -> t1.getPriority().compareTo(t2.getPriority()));
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Info");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
