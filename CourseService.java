import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CourseService {

    private List<Lesson> lessons = new ArrayList<>();

    public void addLesson(Lesson lesson) {
        lessons.add(lesson);
    }

    public List<Lesson> getSortedLessons() {
        lessons.sort(Comparator.comparing(Lesson::getTitle));
        return lessons;
    }

    public List<Lesson> getCompletedLessons() {
        List<Lesson> completed = new ArrayList<>();

        for (Lesson lesson : lessons) {
            if (lesson.isCompleted()) {
                completed.add(lesson);
            }
        }

        return completed;
    }
}