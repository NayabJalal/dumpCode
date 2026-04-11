package oops.polyMorphism.runTime;
interface Computer{
    void code();
}
class Laptop implements Computer {
    public void code() {
        System.out.println("Compile, Run, Code");
    }
}
class Desktop implements Computer{
       public void code() {
            System.out.println("Compile, Run, Code : Faster");
    }
}
    class Developer{
    public void devApp(Computer lap){
        lap.code();
    }
}
public class Demo{
    public static void main(String[] args) {
        Computer lap = new Laptop();
        Computer desk = new Desktop();

        Developer nayab = new Developer();
        nayab.devApp(lap);
    }
}
