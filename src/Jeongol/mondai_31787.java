package Jeongol;

import java.util.Scanner;

class Player {
    private String name;
    private int level;
    private int health;

    public Player(String name, int level, int health) {
        // 전달받은 이름, 레벨, 체력을 인스턴스 변수에 저장하시오.
        this.name = name;
        this.level = level;
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }
}

public class mondai_31787 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        Player[] players = new Player[t];
        players = new Player[t];

        for (int test = 0; test < t; test++) {
            String name = sc.next();
            int level = sc.nextInt();
            int health = sc.nextInt();
            Player player = new Player(name, level, health);
            players[test] = player;
        }
        for (int i=0; i<t; i++){
            System.out.println(players[i].getName() + " " + players[i].getLevel() + " " + players[i].getHealth());
        }
    }
}
