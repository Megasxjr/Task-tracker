package TaskTracker;
import java.util.ArrayList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * TaskTracker
 */
public class TaskTracker {

    public static void main(String[] args) {

        ArrayList<Task> tasks = new ArrayList<Task>();

        loadTasks(tasks);



        if (args.length == 0) {
            System.out.println("Please provide a command");
            return;
        }

        String command = args[0];

        if (command.equals("add")) {
            addTask(tasks, args);
            saveTasks(tasks);
            return;

        } else if (command.equals("delete")) {
            deleteTask(tasks, args);
            saveTasks(tasks);
            return;

        } else if (command.equals("update")) {
            updateTask(tasks, args);
            saveTasks(tasks);
            return;

        } else if (command.equals("list")) {
            listTasks(tasks);
            return;

        } else if (command.equals("markDone")) {
            markTaskStatus(tasks, args, "done");
            saveTasks(tasks);
            return;

        } else if (command.equals("markInProgress")) {
            markTaskStatus(tasks, args, "in-progress");
            saveTasks(tasks);
            return;

        } else if (command.equals("listInProgress")) {
            listTasksByStatus(tasks, "in-progress");
            return;

        } else if (command.equals("listNotDone")) {
            listNotDoneTasks(tasks);
            return;

        } else if (command.equals("listDone")) {
            listTasksByStatus(tasks, "done");
            return;

        } else {
            System.out.println("Invalid command");
            return;
        }


        
    }

    public static void addTask(ArrayList<Task> tasks, String[] args) {
         String description = args[1];
        String id = "" + tasks.size();
        Task newTask = new Task(id, description);
        tasks.add(newTask);
        System.out.println("Added task: " + description);
    }

    public static String tasksToJson(ArrayList<Task> tasks) {
        String json = "";
        for (int i = 0; i < tasks.size(); i++) {
            if (i != 0) {
                json += ",";
            }
            json += tasks.get(i).toJsonString();
        }
        return "[" + json + "]";
    }

    public static void saveTasks(ArrayList<Task> tasks) {
        String json = tasksToJson(tasks);
        Path path = Paths.get("tasks.json");
        try {
            Files.writeString(path, json);
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public static void loadTasks(ArrayList<Task> tasks) {
        Path path = Paths.get("tasks.json");
        String content = "";
        try {
            content = Files.readString(path);
        } catch (IOException e) {
            // Files doesn't exist yet - that's fine, tasks stays empty
        }
        if (!content.isEmpty()) {
        String inner = content.substring(1, content.length() - 1); 

        String[] taskChunks = inner.split("\\},\\{");

        for (int i = 0; i < taskChunks.length; i++) {
            String chunk = taskChunks[i];
            if (i != 0) {
                chunk = "{" + chunk;
            }
            if (i != taskChunks.length - 1) {
                chunk = chunk + "}";   
            }
            String[] pairs = chunk.substring(1, chunk.length() - 1).split(",");
            // Task ID
            String[] keyValueTaskId = pairs[0].split(":");
            String valueId = keyValueTaskId[1].trim();
            valueId = valueId.substring(1, valueId.length() - 1);
            // task Description
            String[] keyValueTaskDescription = pairs[1].split(":");
            String valueDescription = keyValueTaskDescription[1].trim();
            valueDescription = valueDescription.substring(1, valueDescription.length() - 1);
            // task Status
            String[] keyValueTaskStatus = pairs[2].split(":");
            String valueStatus = keyValueTaskStatus[1].trim();
            valueStatus = valueStatus.substring(1, valueStatus.length() - 1);
            // load the task into the tasks array
            Task loadedTask = new Task(valueId, valueDescription);
            loadedTask.setTaskStatus(valueStatus);
            tasks.add(loadedTask);

        }
        } 

    }

    public static void deleteTask(ArrayList<Task> tasks, String[] args) {
        String id = args[1];
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getTaskId().equals(id)) {
                tasks.remove(i);
                System.out.println("Deleted task with ID: " + id);
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }

    public static void updateTask(ArrayList<Task> tasks, String[] args) {
        String id = args[1];
        String newDescription = args[2];
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getTaskId().equals(id)) {
                tasks.get(i).setTaskDescription(newDescription);
                System.out.println("Updated task with ID: " + id);
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }

    public static void markTaskStatus(ArrayList<Task> tasks, String[] args, String newStatus) {
        String id = args[1];
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getTaskId().equals(id)) {
                tasks.get(i).setTaskStatus(newStatus);
                System.out.println("Marked task with ID: " + id + " as " + newStatus);
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }

    public static void listTasks(ArrayList<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        for (Task task : tasks) {
            System.out.println("ID: " + task.getTaskId() + ", Description: " + task.getTaskDescription() + ", Status: " + task.getTaskStatus());
        }
    }

    public static void listTasksByStatus(ArrayList<Task> tasks, String status) {
        // loop through tasks and print only those with the given status
        boolean found = false;
        for (Task task : tasks) {
            if (task.getTaskStatus().equals(status)) {
                System.out.println("ID: " + task.getTaskId() + ", Description: " + task.getTaskDescription() + ", Status: " + task.getTaskStatus());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No tasks with status: " + status);
        }
    }

    public static void listNotDoneTasks(ArrayList<Task> tasks) {
        // loop through tasks and print only those that are not done
        boolean found = false;
        for (Task task : tasks) {
            if (!task.getTaskStatus().equals("done")) {
                System.out.println("ID: " + task.getTaskId() + ", Description: " + task.getTaskDescription() + ", Status: " + task.getTaskStatus());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No tasks that are not done.");
        }
    }
}