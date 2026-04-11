package javadev.encap;

public class UseStudent {
    public static void main(String[] args) {
        Student s = new Student();

        s.setStudent(-101,"Nayab", 90);
        s.showStudent();

        Student p = new Student();
        p.setStudent(102 , "NayabJalal" , 99);
        p.showStudent();
    }
}
