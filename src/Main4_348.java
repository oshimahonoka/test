package javaTest_2573438;

import java.util.Scanner;

public class Main4_348 {

    static int calcSum(int[] scores) {
        int sum = 0;
        for (int s : scores) {
            sum += s;
        }
        return sum;
    }

    static double calcAvg(int sum, int count) {
        return (double) sum / count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] scores = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print((i + 1) + "教科目の点数を入力してください：");
            int input = sc.nextInt();
            if (input < 0 || input > 100) {
                System.out.println("数字を入力してください。0点とします。");
                scores[i] = 0;
            } else {
                scores[i] = input;
            }
        }

        int sum = calcSum(scores);
        double avg = calcAvg(sum, scores.length);

        System.out.println("合計点は" + sum + "点です");
        System.out.println("平均点は" + avg + "点です");
    }
}
