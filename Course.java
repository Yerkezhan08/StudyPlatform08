
public class Course {
    private String title;
    private CourseStatus status;

    public Course(String title) {
        this.title = title;
        this.status = CourseStatus.DRAFT;
    }

    public String getTitle() {
        return title;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public void publish() {
        status = CourseStatus.PUBLISHED;
    }
}
