package Chapter2.p92;

public class Car {
    String model;
    int speed;

    Car(String model){
        this.model = model;
    }

    void setSpeed (int Speed){
        this.speed = Speed;
    }

    void run(){
        for(int i=10; i<=250; i+=10){
            this.setSpeed(i);
            System.out.println(this.model + "가 달립니다. (시속 : " + this.speed + "km/h)");
        }
    }

    public  static void main(String[] args){
        Car car1 = new Car("Lexus");
        Car car2 = new Car("BMW");

        car1.run();
        car2.run();
    }
}
