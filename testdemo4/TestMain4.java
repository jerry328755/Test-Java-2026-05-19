package testdemo4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class TestMain4 {
    private static HashMap<String, Student> studentMap = new HashMap<>();
    private static HashMap<String, Course> courseMap = new HashMap<>();
    private static ArrayList<Enrollment> enrollmentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    private static String readLine() {
        return scanner.nextLine().trim();
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("==========学生选课系统==========");
            System.out.println("1.添加学生");
            System.out.println("2.添加课程");
            System.out.println("3.学生选课");
            System.out.println("4.查看学生选课列表");
            System.out.println("5.查看课程学生列表");
            System.out.println("6.统计学生总学分");
            System.out.println("7.退出");
            System.out.print("请输入你的选择:");
            String choose = readLine();
            switch (choose) {
                case "1":addStudent();
                    break;
                case "2":addCourse();
                    break;
                case "3":enroll();
                    break;
                case "4":listStudentCourses();
                    break;
                case "5":listCourseStudents();
                    break;
                case "6":calculateTotalCredits();
                    break;
                case "7":System.out.println("退出系统成功!");
                    return ;
                default:
                    System.out.println("无效选项!");
                    break;
            }
        }
    }

    private static void addStudent() {
        System.out.print("请输入学号:");
        String id = readLine();
        if (studentMap.containsKey(id)) {
            System.out.println("学号已存在,添加失败!");
            return;
        }
        System.out.print("请输入姓名:");
        String name = readLine();
        System.out.print("请输入年龄:");
        int age = 0;
        try {
            age = Integer.parseInt(readLine());
        } catch (NumberFormatException e) {
            System.out.println("年龄必须是整数!");
            return;
        }
        try {
            Student s = new Student(id, name, age);
            studentMap.put(id, s);
            System.out.println("学生添加成功!");
        } catch (Exception e) {
            System.out.println("添加失败!" + e.getMessage());
        }
    }

    private static void addCourse() {
        System.out.print("请输入课程编号:");
        String id = readLine();
        if (courseMap.containsKey(id)) {
            System.out.println("课程编号已存在,添加失败!");
            return;
        }
        System.out.print("请输入课程名:");
        String name = readLine();
        System.out.print("请输入学分:");
        double credit = 0.0;
        try {
            credit = Double.parseDouble(readLine());
        } catch (NumberFormatException e) {
            System.out.println("学分必须是浮点数!");
            return;
        }
        try {
            Course c = new Course(id, name, credit);
            courseMap.put(id, c);
            System.out.println("课程添加成功!");
        } catch (Exception e) {
            System.out.println("添加失败!" + e.getMessage());
        }
    }

    private static void enroll() {
        System.out.print("请输入学号: ");
        String studentId = readLine();
        Student student = studentMap.get(studentId);
        if (student == null) {
            System.out.println("学生不存在");
            return;
        }
        System.out.print("请输入课程编号: ");
        String courseCode = readLine();
        Course course = courseMap.get(courseCode);
        if (course == null) {
            System.out.println("课程不存在");
            return;
        }
        // 检查是否已经选过这门课
        for (Enrollment e : enrollmentList) {
            if (e.getStudent().getId().equals(studentId) && e.getCourse().getCode().equals(courseCode)) {
                System.out.println("该学生已经选过这门课！");
                return;
            }
        }
        // 创建选课记录
        try {
            Enrollment enrollment = new Enrollment(student, course);
            enrollmentList.add(enrollment);
            System.out.println("选课成功！");
        } catch (IllegalArgumentException e) {
            System.out.println("选课失败：" + e.getMessage());
        }
    }

    private static void listStudentCourses() {
        System.out.print("请输入学号: ");
        String studentId = readLine();
        Student student = studentMap.get(studentId);
        if (student == null) {
            System.out.println("学生不存在");
            return;
        }
        boolean hasCourses = false;
        for (Enrollment e : enrollmentList) {
            if (e.getStudent().getId().equals(studentId)) {
                Course c = e.getCourse();
                System.out.printf("课程编号: %s, 课程名称: %s, 学分: %.1f\n",
                        c.getCode(), c.getName(), c.getCredit());
                hasCourses = true;
            }
        }
        if (!hasCourses) {
            System.out.println("该学生尚未选任何课程");
        }
    }

    private static void calculateTotalCredits() {
        System.out.print("请输入学号: ");
        String studentId = readLine();
        Student student = studentMap.get(studentId);
        if (student == null) {
            System.out.println("学生不存在");
            return;
        }
        double total = 0.0;
        for (Enrollment e : enrollmentList) {
            if (e.getStudent().getId().equals(studentId)) {
                total += e.getCourse().getCredit();
            }
        }
        System.out.printf("学生 %s 的总学分为: %.1f\n", student.getName(), total);
    }

    private static void listCourseStudents(){
        System.out.print("请输入课程编号:");
        String courseId=readLine();
        Course course=courseMap.get(courseId);
        if(course==null){
            System.out.println("该课程不存在!");
            return ;
        }
        boolean hasCourses=false;
        for (Enrollment e:enrollmentList) {
            if(e.getCourse().getCode().equals(courseId)){
                Student s=e.getStudent();
                System.out.printf("学生学号:%s, 姓名:%s, 年龄:%d",
                s.getId(),s.getName(),s.getAge());
                hasCourses=true;
            }
        }
        if(!hasCourses){
            System.out.println("该课程尚未被任何学生选择!");
        }
    }
}
