package TaskTracker;
public class Task {

    
    private String taskStatus;
    private String taskDescription;
    private String taskId;

    
    public Task(String taskId, String taskDescription) {
        this.taskDescription = taskDescription;
        this.taskStatus = "todo";
        this.taskId = taskId;
    }

    public String getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String toJsonString() {
        return "{\"taskId\": \"" + taskId + "\", \"taskDescription\": \"" + taskDescription + "\", \"taskStatus\": \"" + taskStatus + "\"}";
    }


    
}