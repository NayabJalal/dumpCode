package oops.thisAndSuper;

public class ConstructorChaining {
    private int l , b , h;
    public ConstructorChaining(int l,int b , int h){
        this.l = l;
        this.b = b;
        this.h = h;
    }
    public ConstructorChaining(int side){
        this(side ,side,side); //but this is better.
        //Instead of this we can also Write
//        l = side;
//        b = side;
//        h = side;
    }
    public ConstructorChaining(){
        //same here
        this(0,0,0);
//        l = 0;
//        h = 0;
//        b = 0;
    }
}
