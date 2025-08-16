import java.util.ArrayList;
import java.util.Scanner;

class Student {

    private int studentId;
    private String studentName;
    private double studentCGPA;
    public ArrayList<Course> CourseList = new ArrayList<Course>();

    Student() {

    }

    Student(int stdid, String stdn, double stdc) {
        this.studentId = stdid;
        this.studentName = stdn;
        this.studentCGPA = stdc;

    }

    public int getstdID() {
        return studentId;
    }

    public String getstdName() {
        return studentName;
    }

    public double getstdCGPA() {
        return studentCGPA;
    }

    public void addCourse(Course C) {
        CourseList.add(C);
    }

    public String studisplay() {
        String ans = "Student Id :" + studentId
                + "\nStudent name :" + studentName
                + "\nStudent CGPA :" + studentCGPA;
        return ans;
    }
}

class Faculty {

    private int facultyId;
    private String facultyName, facultyPosition;
    public ArrayList<Course> CourseList = new ArrayList<Course>();
    Faculty() {

    }

    Faculty(int facId, String facName, String facPos) {
        this.facultyId = facId;
        this.facultyName = facName;
        this.facultyPosition = facPos;
    }

    public int getfacID() {
        return facultyId;
    }

    public String getfacName() {
        return facultyName;
    }
    public void addCourse(Course C) {
        CourseList.add(C);
    }
    public String facdisplay() {
        String ans = "Faculty Id :" + facultyId
                + "\nFaculty name :" + facultyName
                + "\nFaculty position :" + facultyPosition;
        return ans;
    }

}

class Course {

    String courseId, courseTitle;
    double credit;
    public ArrayList<Student> stu = new ArrayList<Student>();
    private Faculty fac;
    public int numberOfStudents;

    Course() {

    }

    Course(String couId, String couTitle, double couCredit) {
        this.courseId = couId;
        this.courseTitle = couTitle;
        this.credit = couCredit;
    }

    Course(int stdnum) {
        this.numberOfStudents = stdnum;
    }

    public String getcouID() {
        return courseId;
    }

    public String getcouTitle() {
        return courseTitle;
    }

    public double getcouCredit() {
        return credit;
    }

    public int getnum() {
        return numberOfStudents;
    }

    public Faculty getfac() {
        return fac;
    }

    public String coudisplay() {
        String ans = "Course Id :" + courseId
                + "\nCourse Title :" + courseTitle
                + "\nCourse credit :" + credit;
        return ans;
    }

    public void addStudent(Student S) {
       
        stu.add(S);
       
    }

    public void addFaculty(Faculty F) {
        fac = F;

    }

    public void dropStudent() {
        stu.add(null);
    }

    public void dropFaculty(Faculty F) {
        fac = null;

    }

    public String coudisplaywithfac() {
        return "Faculty Information:\n\t" + fac.facdisplay();
    }

    public String coudisplaywithstu() {
        String ans = "";
        for (int i = 0; i < stu.size(); i++) {
            ans = stu.get(i).studisplay();
        }
        return "Student Information:\n\t" + ans;
    }

}

public class ClassRelationships {

    public static ArrayList<Student> std = new ArrayList<Student>();
    public static ArrayList<Faculty> fal = new ArrayList<Faculty>();
    public static ArrayList<Course> cor = new ArrayList<Course>();

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int input1, input2;
        int index = 0;
        while (true) {
            System.out.println("1. Add");
            System.out.println("2. Delete");
            System.out.println("3. Update");
            System.out.println("4. Print");
            System.out.println("5. Search");
            System.out.println();
            System.out.print("Enter option: ");
            input1 = inp.nextInt();
            if (input1 == 1) {
                System.out.println();
                System.out.println("1. Add a Student");
                System.out.println("2. Add a Faculty");
                System.out.println("3. Add a Course");
                System.out.println("4. Add a student in a course.");
                System.out.println("5. Add a faculty in a course.");
                System.out.println();
                System.out.print("Enter option: ");
                input2 = inp.nextInt();
                System.out.println();
                if (input2 == 1) {
                    System.out.print("Enter the Student's ID: ");
                    int sid = inp.nextInt();
                    System.out.print("Enter the Student's name: ");
                    String sname = inp.nextLine();
                    sname = inp.nextLine();
                    System.out.print("Enter the Student's CGPA: ");
                    double sCGPA = inp.nextDouble();
                    Student S = new Student(sid, sname, sCGPA);
                    std.add(S);
                    int stdnum = std.size();
                    Course C = new Course(stdnum);
                    cor.add(C);
                } else if (input2 == 2) {
                    System.out.print("Enter the Faculty's ID: ");
                    int fid = inp.nextInt();
                    System.out.print("Enter the Faculty's name: ");
                    String fname = inp.nextLine();
                    fname = inp.nextLine();
                    System.out.print("Enter the Faculty's position: ");
                    String fpos = inp.nextLine();

                    Faculty F = new Faculty(fid, fname, fpos);
                    fal.add(F);
                } else if (input2 == 3) {
                    System.out.print("Enter the Course ID: ");
                    String cid = inp.next();
                    System.out.print("Enter the Course Title: ");
                    String ctitle = inp.nextLine();
                    ctitle = inp.nextLine();
                    System.out.print("Enter the Course credit: ");
                    double cre = inp.nextDouble();
                    Course C = new Course(cid, ctitle, cre);
                    cor.add(C);
                } else if (input2 == 4) {
                    System.out.print("Enter the Course ID: ");
                    String cid = inp.next();
                    for (int i = 0; i < cor.size(); i++) {
                        if (cid.equals(cor.get(i).getcouID())) {
                            System.out.print("Enter the Student ID: ");
                            int sid = inp.nextInt();
                            for (int j = 0; j < std.size(); j++) {
                                if (sid == std.get(j).getstdID()) {
                                    cor.get(i).addStudent(std.get(j));
                                    std.get(j).addCourse(cor.get(i));
                                    System.out.println("Add successfully");
                                    cor.get(i).numberOfStudents+=1;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                } else if (input2 == 5) {
                    System.out.print("Enter the Course ID: ");
                    String cid = inp.next();
                    for (int i = 0; i < cor.size(); i++) {
                        if (cid.equals(cor.get(i).getcouID())) {
                            System.out.print("Enter the Faculty ID: ");
                            int fid = inp.nextInt();
                            for (int j = 0; j < fal.size(); j++) {
                                if (fid == fal.get(j).getfacID()) {
                                    cor.get(i).addFaculty(fal.get(j));
                                    fal.get(j).addCourse(cor.get(i));
                                    break;
                                }
                            }
                            break;
                        }
                    }
                } else {
                    System.out.println("Invalid. :'(");
                }
            } else if (input1 == 2) {
                System.out.println();
                System.out.println("1. Delete a Student");
                System.out.println("2. Delete a Faculty");
                System.out.println("3. Delete a Course");
                System.out.println();
                System.out.print("Enter option: ");
                input2 = inp.nextInt();
                if (input2 == 1) {
                    System.out.print("Enter the Student's ID: ");
                    int sid = inp.nextInt();
                    for (int i = 0; i < std.size(); i++) {

                        if (sid == std.get(i).getstdID()) {
                            index = i;
                            break;
                        }

                    }
                    std.remove(index);
                } else if (input2 == 2) {
                    System.out.print("Enter the Faculty's ID: ");
                    int fid = inp.nextInt();
                    for (int i = 0; i < fal.size(); i++) {

                        if (fid == fal.get(i).getfacID()) {
                            index = i;
                            break;
                        }

                    }
                    fal.remove(index);
                } else if (input2 == 3) {
                    System.out.print("Enter the Course ID: ");
                    String cid = inp.next();
                    for (int i = 0; i < cor.size(); i++) {

                        if (cid.equals(cor.get(i).getcouID())) {
                            index = i;
                            break;
                        }

                    }
                    cor.remove(index);
                } else {
                    System.out.println("Invalid.");
                }
            } else if (input1 == 3) {
                System.out.println();
                System.out.println("1. Update a Student");
                System.out.println("2. Update a Faculty");
                System.out.println("3. Update a Course");
                System.out.println();
                System.out.print("Enter option: ");
                input2 = inp.nextInt();
                if (input2 == 1) {
                    System.out.print("Enter the Student's ID: ");
                    int sid = inp.nextInt();
                    String sname = "";
                    for (int i = 0; i < std.size(); i++) {

                        if (sid == std.get(i).getstdID()) {
                            sname = std.get(i).getstdName();
                            System.out.print("Enter new CGPA: ");
                            double sCGPA = inp.nextDouble();
                            std.set(index, new Student(sid, sname, sCGPA));
                            break;
                        }

                    }

                } else if (input2 == 2) {
                    System.out.print("Enter the Faculty's ID: ");
                    int fid = inp.nextInt();
                    String fname = "";
                    String fpos = "";
                    for (int i = 0; i < fal.size(); i++) {

                        if (fid == fal.get(i).getfacID()) {
                            fname = fal.get(i).getfacName();
                            System.out.print("Enter new position: ");
                            fpos = inp.nextLine();
                            fal.set(index, new Faculty(fid, fname, fpos));
                            break;
                        }

                    }

                } else if (input2 == 3) {
                    System.out.print("Enter the Course ID: ");
                    String cid = inp.next();

                    for (int i = 0; i < cor.size(); i++) {

                        if (cid.equals(cor.get(i).getcouID())) {
                            String ctitle = cor.get(i).getcouTitle();
                            double cre = cor.get(i).getcouCredit();

                            System.out.print("Enter new CourseID: ");
                            cid = inp.next();
                            cor.set(index, new Course(cid, ctitle, cre));
                            break;
                        }

                    }

                } else {
                    System.out.println("Invalid.");
                }
            } else if (input1 == 4) {
                System.out.println();
                System.out.println("1. Print all Student.");
                System.out.println("2. Print all Faculty.");
                System.out.println("3. Print all Course.");
                System.out.println("4. Print information of a student.");
                System.out.println("5. Print information of a faculty.");
                System.out.println("6. Print information of a course.");
                System.out.println("7. Print student list and faculty information of a course.");
                System.out.println("8. Print courses taken by a student.");
                System.out.println();
                System.out.println("Enter option: ");
                input2 = inp.nextInt();
                if (input2 == 1) {
                    for (int i = 0; i < std.size(); i++) {
                        System.out.println(std.get(i).studisplay());
                    }

                } else if (input2 == 2) {
                    for (int i = 0; i < fal.size(); i++) {
                        System.out.println(fal.get(i).facdisplay());
                    }

                } else if (input2 == 3) {
                    for (int i = 0; i < cor.size(); i++) {
                        System.out.println(cor.get(i).coudisplay());
                    }

                } else if (input2 == 4) {
                    System.out.print("Enter Student ID: ");
                    int sid = inp.nextInt();
                    for (int i = 0; i < std.size(); i++) {
                        if (sid == std.get(i).getstdID()) {
                            System.out.println(std.get(i).studisplay());

                        }
                    }
                } else if (input2 == 5) {
                    System.out.print("Enter Faculty ID: ");
                    int fid = inp.nextInt();
                    for (int i = 0; i < fal.size(); i++) {
                        if (fid == fal.get(i).getfacID()) {
                            System.out.println(fal.get(i).facdisplay());
                            break;
                        }
                    }
                } else if (input2 == 6) {
                    System.out.print("Enter Course ID: ");
                    String cid = inp.next();
                    for (int i = 0; i < cor.size(); i++) {
                        if (cid.equals(cor.get(i).getcouID())) {
                            System.out.println(cor.get(i).coudisplay());
                            break;
                        }
                    }
                } else if (input2 == 7) {
                    System.out.print("Enter the Course ID: ");
                    String cid = inp.next();
                    for (int i = 0; i < cor.size(); i++) {
                        if (cid.equals(cor.get(i).getcouID())) {
                            for (int j = 0; j < cor.get(i).getnum(); j++) {
                                System.out.println(cor.get(i).stu.get(j).studisplay());
                            }
                            System.out.println(cor.get(i).getfac().facdisplay());
                            break;
                        }
                    }
                } else if (input2 == 8) {
                    System.out.print("Enter the Student ID: ");
                    int sid = inp.nextInt();
                    for (int i = 0; i < std.size(); i++) {
                        if (sid == std.get(i).getstdID()) {
                            for (int j = 0; j < std.get(i).CourseList.size(); j++) {
                                System.out.println(std.get(i).CourseList.get(j).coudisplay());
                            }
                            break;
                        }
                    }
                }
            } else if (input1 == 5) {
                System.out.println();
                System.out.println("1. Search a Student.");
                System.out.println("2. Search a Faculty.");
                System.out.println("3. Search a Course.");
                System.out.println("4. Search whether a student takes course.");
                System.out.println("5. Search whether a faculty teaches a course.");
                System.out.println("6. Search courses taken by a student.");
                System.out.println("7. Search courses taught by a faculty.");
                System.out.println();
                System.out.print("Enter option: ");
                input2 = inp.nextInt();
                if (input2 == 1) {
                    System.out.print("Enter Student ID: ");
                    int sid = inp.nextInt();
                    for (int i = 0; i < std.size(); i++) {
                        if (sid == std.get(i).getstdID()) {
                            System.out.println("YES");
                            break;

                        }
                    }
                } else if (input2 == 2) {
                    System.out.print("Enter Faculty ID: ");
                    int fid = inp.nextInt();
                    for (int i = 0; i < fal.size(); i++) {
                        if (fid == fal.get(i).getfacID()) {
                            System.out.println("YES");
                            break;
                        }
                    }
                } else if (input2 == 3) {
                    System.out.print("Enter Course ID: ");
                    String cid = inp.next();
                    for (int i = 0; i < cor.size(); i++) {
                        if (cid.equals(cor.get(i).getcouID())) {
                            System.out.println("YES");
                            break;
                        }
                    }
                } else if (input2 == 4) {
                    System.out.print("Enter Course ID: ");
                    String cid = inp.next();
                    for (int i = 0; i < cor.size(); i++) {
                        if (cid.equals(cor.get(i).getcouID())) {
                            int sid = inp.nextInt();
                            for (int j = 0; j < cor.get(i).getnum(); j++) {
                                if (sid == cor.get(i).stu.get(j).getstdID()) {

                                    System.out.println("YES");
                                    break;

                                }
                            }
                        }
                    }
                } else if (input2 == 5) {
                    System.out.print("Enter Course ID: ");
                    String cid = inp.next();
                    for (int i = 0; i < cor.size(); i++) {
                        if (cid.equals(cor.get(i).getcouID())) {
                            int fid = inp.nextInt();

                            if (fid == cor.get(i).getfac().getfacID()) {

                                System.out.println("YES");
                                break;

                            }

                        }
                    }
                } else if (input2 == 6) {
                    System.out.print("Enter the Student ID: ");
                    int sid = inp.nextInt();
                    for (int i = 0; i < std.size(); i++) {
                        if (sid == std.get(i).getstdID()) {
                            for (int j = 0; j < std.get(i).CourseList.size(); j++) {
                                System.out.println(std.get(i).CourseList.get(j).coudisplay());
                            }
                            break;
                        }
                    }
                } else if (input2 == 7) {
                    System.out.print("Enter the Faculty ID: ");
                    int fid = inp.nextInt();
                    for (int i = 0; i < fal.size(); i++) {
                        if (fid == fal.get(i).getfacID()) {
                            for (int j = 0; j < fal.get(i).CourseList.size(); j++) {
                                System.out.println(fal.get(i).CourseList.get(j).coudisplay());
                            }
                            break;
                        }
                    }
                }

            }

        }

    }
}
