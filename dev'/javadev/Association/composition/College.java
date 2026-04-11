package javadev.Association.composition;

public class College {
    private String clgName;
    private int estYear;
    private final Department dept; //bina dept ka call ho jaiga!! toh use Final
    public College(String clgName, int estYear , String deptName, String hodName){
        this.clgName = clgName;
        this.estYear = estYear;
        dept = new Department(deptName, hodName);
    }
    private class Department{
        private String deptName;
        private String hodName;

        public Department(String deptName, String hodName){
            this.deptName = deptName;
            this.hodName = hodName;
        }
        public String toString(){
            return "Department Name : " + this.deptName + " HOD Name : " +this.hodName; //this optional here...
        }
    }
    public void showDetails(){
        System.out.println("College Name : " +this.clgName + " Establishment Year : " + this.estYear);
        System.out.println("Department Details : " +dept);
    }
}

