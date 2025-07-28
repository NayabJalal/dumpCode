package javadev;

import javax.swing.*;
import java.io.*;

//public class PrintwithoutPrint {
//    public static void main(String[] args) {
//        Console console = System.console();
//        if (console != null) {
//            console.writer().write("Hello, World!");
//            console.flush();
//        }
//    }
//}


//public class PrintWithoutPrint {
//    public static void main(String[] args) throws IOException {
//        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
//        writer.write("Hello, World!");
//        writer.flush(); // Ensure output is displayed
//    }
//}

//import java.io.PrintWriter;
//
//public class PrintWithoutPrint {
//    public static void main(String[] args) {
//        PrintWriter writer = new PrintWriter(System.out, true);
//        writer.write("Hello, World!");
//        writer.flush();
//    }
//}

//import javax.swing.JOptionPane;
//
//public class PrintWithoutPrint {
//    public static void main(String[] args) {
//        JOptionPane.showMessageDialog(null, "Hello, World!");
//    }
//}

public class PrintWithoutPrint {
    public static void main(String[] args) throws IOException{
        System.out.println("Enter a number: ");
        InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(in);
        int num = Integer.parseInt(bf.readLine());
        bf.close();
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        writer.write("You entered: "+ num);
        writer.flush();
    }
}







