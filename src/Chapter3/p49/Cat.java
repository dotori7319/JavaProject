package Chapter3.p49;

import Chapter3.p49.Animal;

public class Cat extends Animal {
    public Cat(){
        this.kind = "포유류";
    }

    @Override
    public void sound(){
        System.out.println("Miyao");
    }
}
