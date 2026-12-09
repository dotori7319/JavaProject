package Chapter3.p60;

public class JetPlane extends Plane implements Flyable, Soundable{
    @Override
    public void sound(){
        System.out.println("JetOto : Pewwwwww");
    }
    @Override
    public void fly(){
        System.out.println("Jet Going");
    }
}
