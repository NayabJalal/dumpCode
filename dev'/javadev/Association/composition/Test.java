package javadev.Association.composition;

public class Test{
    public static void main(String[] args) {
        //Department department = new Department(); No direct exist of Department here
        //THis shows the Strong relationship, inorder to get Department obj Ask From College!!!
        College clg = new College("NSHM" , 1990,"CSE","Bijoy");
        clg.showDetails();
    }
    //College Name : NSHM Establishment Year : 1990
    //Department Details : Department Name : CSE HOD Name : Bijoy
}
