package testdemo4;

public class Enrollment {
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        if (student == null) {
            throw new IllegalArgumentException("警告:学生对象为空");
        } else {
            this.student = student;
        }
        if (course == null) {
            throw new IllegalArgumentException("警告:课程对象为空");
        } else {
            this.course = course;
        }
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Enrollment e = (Enrollment) obj;
        return student.getId().equals(e.student.getId()) &&
                course.getCode().equals(e.course.getCode());
    }

    @Override
    public int hashCode() {
        return 31 * student.getId().hashCode() + course.getCode().hashCode();
    }

    @Override
    public String toString() {
        String s="选课记录类:学生姓名:"+student.getName()+", 选课课程:"+course.getName();
        return s;
    }

}
