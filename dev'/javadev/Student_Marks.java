package javadev;

class Student {
        int rollno;
        String name;
        int marks;
}
public class Student_Marks{
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        s1.rollno = 1;
        s1.name = "Nayab";
        s1.marks = 99;

        s2.rollno = 3;
        s2.name = "XYZZ";
        s2.marks = 78;

        s3.rollno = 5;
        s3.name = "XYZZZ";
        s3.marks = 88;
        //System.out.println(s1); it will give random address
        // create array of student
        Student students[] = new Student[3]; // array which holds student refrences
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

//        for (int i = 0; i < students.length; i++) {
//            System.out.println(students[i].name + " : " + students[i].marks);
//        }
        for(Student stud : students){
            System.out.println(stud.name + " : " + stud.marks);
        }//enhanced for loops for arrays
    }
}
