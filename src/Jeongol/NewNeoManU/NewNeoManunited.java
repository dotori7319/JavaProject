package Jeongol.NewNeoManU;

import java.util.Scanner;

public class NewNeoManunited {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = {"Kang", "Kayle", "Lowren",
                "Antony", "Rahti", "Leo",
                "Young", "Kai", "Phillipe", "Bryne", "Martin",
                "Hermes", "Sesko", "Alex",
                "Mejbri", "Koopmeiners", "Pauler",
                "Balde", "Schlotterbeck", "Lindelof", "Dalot", "Henderson"};

        String[] statNames = {"PAC", "GOL", "PAS", "PHY", "DEF",
                "STR", "STM", "CRS", "LED", "HED",
                "BRN", "DRI", "GKP"};

        String[] position = {"FW","FW","FW",
                "MF","MF","MF",
                "DF","DF","DF","DF","GK",
                "FW","FW","FW",
                "MF","MF","MF",
                "DF","DF","DF","DF","GK"};

        int[] backnumber = {7,9,11,10,6,8,2,3,4,5,1,12,39,18,25,21,14,15,24,22,19,23};

        //      PAC,GOL,PAS,PHY,DEF,STR,STM,CRS,LED,HED,BRN,DRI,GKP
        int[][] stats = {
                {90, 95, 85, 90, 85, 85, 82, 80, 86, 88, 80, 80, 25},
                {84, 88, 90, 93, 62, 90, 75, 70, 80, 84, 75, 70, 15},
                {94, 97, 82, 85, 65, 82, 82, 84, 78, 86, 75, 88, 25},
                {92, 82, 88, 82, 80, 76, 94, 72, 82, 68, 92, 98, 15},
                {84, 80, 98, 82, 84, 78, 94, 96, 76, 62, 90, 78, 20},
                {87, 82, 94, 94, 94, 92, 96, 84, 94, 88, 94, 78, 28},
                {86, 55, 92, 86, 90, 86, 92, 86, 76, 70, 80, 82, 15},
                {86, 50, 82, 98, 94, 94, 86, 66, 76, 90, 80, 58, 15},
                {92, 64, 88, 96, 92, 96, 90, 86, 82, 90, 83, 66, 20},
                {86, 60, 84, 78, 82, 78, 94, 88, 74, 62, 90, 82, 15},
                {84, 20, 84, 90, 44, 88, 84, 36, 72, 68, 70, 38, 96},
                {96, 86, 82, 80, 65, 75, 80, 85, 76, 68, 80, 84, 15},
                {85, 86, 78, 88, 62, 85, 75, 70, 65, 82, 70, 74, 15},
                {89, 83, 86, 82, 75, 78, 88, 86, 77, 76, 75, 90, 15},
                {72, 62, 78, 68, 60, 66, 64, 72, 62, 68, 62, 68, 15},
                {72, 64, 82, 76, 68, 72, 74, 82, 76, 72, 73, 68, 15},
                {82, 66, 84, 96, 94, 92, 86, 84, 88, 84, 88, 74, 20},
                {84, 55, 72, 66, 70, 66, 72, 78, 56, 66, 66, 72, 10},
                {76, 40, 80, 88, 84, 84, 76, 66, 66, 84, 60, 60, 15},
                {82, 40, 78, 76, 75, 74, 70, 66, 72, 72, 63, 56, 15},
                {83, 60, 82, 76, 72, 72, 74, 78, 70, 72, 70, 72, 15},
                {82, 20, 76, 83, 44, 83, 80, 36, 64, 58, 60, 38, 82}
        };
        while(true){
            System.out.println();
            System.out.println("===== NEW NEO MAN UNITED =====");
            System.out.println("Available stats: PAC, GOL, PAS, PHY, DEF");
            System.out.println("                 STR, STM, CRS, LED, HED");
            System.out.println("                 BRN, DRI, GKP, PLAYER");
            System.out.println("Type exit to quit.");
            System.out.print("Command: ");

            String command = sc.next();

            if (command.equalsIgnoreCase("player")){
                System.out.print("Player name: ");
                String searchName = sc.next();

                int playerIndex = -1;

                for (int i=0; i< names.length; i++){
                    if (names[i].equalsIgnoreCase(searchName)){
                        playerIndex = i;
                        break;
                    }
                }

                if(playerIndex == -1){
                    System.out.println("Player Not Found");
                    continue;
                }

                System.out.println("===== PLAYER INFORMATION =====");
                System.out.println("Name        : "+names[playerIndex]);
                System.out.println("Backnumber  : "+backnumber[playerIndex]);
                System.out.println("Position    : "+position[playerIndex]);

                int sum = 0;
                int count = 0;
                int ststCount = stats[playerIndex].length;

                //능력치 출력 및 합계 계산
                for (int i = 0; i < stats[playerIndex].length; i++) {
                //PAC,GOL,PAS,PHY,DEF,STR,STM,CRS,LED,HED,BRN,DRI,GKP
                    //공격수
                    if (position[playerIndex].equals("FW")) {
                        if (i == 4 || i == 12 || i == 2){
                            continue;
                        }
                    }

                    //미드필더
                    if (position[playerIndex].equals("MF")) {
                        if (i == 1 || i == 12){
                            continue;
                        }
                    }

                    //수비수
                    if (position[playerIndex].equals("DF")) {
                        if (i == 1 || i == 12 || i == 9 || i == 11 || i == 7){
                            continue;
                        }
                    }

                    //골키퍼
                    if (position[playerIndex].equals("GK")) {
                        if (i == 1 || i == 4 || i == 7 || i == 9 || i == 10 || i == 11) {
                            continue;
                        }
                    }

                    System.out.println(statNames[i] + " : " + stats[playerIndex][i]);

                    sum += stats[playerIndex][i];
                    count++;
                }

                double avg = (double) sum / count;

                System.out.printf("Overall Average : %.0f%n", avg);

                continue;
            }

            if (command.equalsIgnoreCase("exit")) {
                System.out.println("Program 종료");
                break;
            }

            // 입력한 능력치가 몇 번째 열인지 찾기
            int col = -1;

            for (int i = 0; i < statNames.length; i++) {
                if (command.equalsIgnoreCase(statNames[i])) {
                    col = i;
                    break;
                }
            }
            if (col == -1) {
                System.out.println("Invalid Command");
                continue;
            }
            // 내림차순 정렬
            for (int i = 0; i < names.length - 1; i++) {
                for (int j = 0; j < names.length - 1 - i; j++) {
                    if (stats[j][col] < stats[j + 1][col]) {
                        // 선수 이름 교환
                        String tempName = names[j];
                        names[j] = names[j + 1];
                        names[j + 1] = tempName;
                        // 선수 능력치 교환
                        int[] tempStats = stats[j];
                        stats[j] = stats[j + 1];
                        stats[j + 1] = tempStats;
                    }
                }
            }

            // 순위 출력
            System.out.println();
            System.out.println("===== " + command.toUpperCase() + " RANKING =====");
            for (int i = 0; i < names.length; i++) {
                System.out.printf(
                        "%2d. %-15s %d%n",
                        i + 1,
                        names[i],
                        stats[i][col]
                );
            }
        }
    }
}