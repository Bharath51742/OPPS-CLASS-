
class StudentDataBase {
    String name;
    int rollno;
    int marks;

    StudentDataBase(String name, int rollno, int marks) {
        this.name = name;
        this.rollno = rollno;
        this.marks = marks;
    }

    void display() {
        System.out.println("Name = " + name);
        System.out.println("Roll No = " + rollno);
        System.out.println("Marks = " + marks);
    }

    void checkResult() {
        if (marks >= 35) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }

    public static void main(String[] args) {
        StudentDataBase s1 = new StudentDataBase("Alice", 67, 50);
        StudentDataBase s2 = new StudentDataBase("Bob", 66, 25);

        s1.display();
        s1.checkResult();

        s2.display();
        s2.checkResult();
    }
}
