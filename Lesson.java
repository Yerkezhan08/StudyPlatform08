public class Lesson {
    private String title;
    private int duration;
    private String difficultyLevel;

    public Lesson(String title, int duration, String difficultyLevel) {
        this.title = title;
        this.duration = duration;
        this.difficultyLevel = difficultyLevel;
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
}