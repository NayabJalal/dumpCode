package dsa;

import java.util.Scanner;

public class NestedSwitchExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Department (1: CSE, 2: ECE, 3: ME): ");
        int department = sc.nextInt();

        System.out.println("Enter Year (1-4): ");
        int year = sc.nextInt();

        sc.close();

        switch (department) {
            case 1: // CSE Department
                System.out.println("Department: Computer Science & Engineering");
                switch (year) {
                    case 1:
                        System.out.println("Subjects: Programming Fundamentals, Mathematics");
                        break;
                    case 2:
                        System.out.println("Subjects: Data Structures, OOP with Java");
                        break;
                    case 3:
                        System.out.println("Subjects: Operating Systems, Database Management");
                        break;
                    case 4:
                        System.out.println("Subjects: Machine Learning, Cloud Computing");
                        break;
                    default:
                        System.out.println("Invalid Year!");
                }
                break;

            case 2: // ECE Department
                System.out.println("Department: Electronics & Communication Engineering");
                switch (year) {
                    case 1:
                        System.out.println("Subjects: Basic Electronics, Mathematics");
                        break;
                    case 2:
                        System.out.println("Subjects: Digital Electronics, Signals & Systems");
                        break;
                    case 3:
                        System.out.println("Subjects: Microprocessors, Communication Systems");
                        break;
                    case 4:
                        System.out.println("Subjects: Embedded Systems, VLSI Design");
                        break;
                    default:
                        System.out.println("Invalid Year!");
                }
                break;

            case 3: // ME Department
                System.out.println("Department: Mechanical Engineering");
                switch (year) {
                    case 1:
                        System.out.println("Subjects: Engineering Mechanics, Mathematics");
                        break;
                    case 2:
                        System.out.println("Subjects: Thermodynamics, Fluid Mechanics");
                        break;
                    case 3:
                        System.out.println("Subjects: Machine Design, Manufacturing Process");
                        break;
                    case 4:
                        System.out.println("Subjects: Robotics, CAD/CAM");
                        break;
                    default:
                        System.out.println("Invalid Year!");
                }
                break;

            default:
                System.out.println("Invalid Department!");
        }
    }
}

