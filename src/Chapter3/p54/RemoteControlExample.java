package Chapter3.p54;

public class RemoteControlExample {
    public static void main(String[] args) {
        RemoteControl rc1;
        rc1 = new Television();
        rc1.turnOn();
        rc1.turnOff();

        rc1 = new Audio();
        rc1.turnOn();
        rc1.turnOff();

        RemoteControl rc2 = new RemoteControl() {
            @Override
            public void turnOn() {
                System.out.println("RemoteControl - trunOn()");
            }

            @Override
            public void turnOff() {
                System.out.println("RemoteControl - trunOff()");
            }

            @Override
            public void setVolume(int volume) {

            }
        };

        rc2.turnOn();
        rc2.turnOff();

    }
}