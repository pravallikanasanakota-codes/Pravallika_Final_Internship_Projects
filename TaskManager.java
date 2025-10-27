
import java.util.*;

public class TaskManager {
    private PriorityQueue<Task> taskQueue;

    public TaskManager() {
        taskQueue = new PriorityQueue<>(Comparator.comparing(Task::getPriority));
    }

    public void addTask(Task task) {
        taskQueue.offer(task);
    }

    public void deleteTask(Task task) {
        taskQueue.remove(task);
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(taskQueue);
    }
}
