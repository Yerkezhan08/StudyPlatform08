public class Lesson {
    private String title;
    private int duration;
    private String difficultyLevel;
    private boolean completed;

    public Lesson(String title, int duration, String difficultyLevel) {
        this.title = title;
        this.duration = duration;
        this.difficultyLevel = difficultyLevel;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public String getLessonInfo() {
    return title + " | " + duration + " минут | " + difficultyLevel;
}

public boolean isCompleted() {
    return completed;
}

public void setCompleted(boolean completed) {
    this.completed = completed;
}
}