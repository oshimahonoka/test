package javaTest_2573438;

public class Main5_348 {

    public static void main(String[] args) {

        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("現在のパスワードを入力してください：");
        String password = sc.nextLine();

        System.out.println("セキュリティ上の問題を発見しました。");
        System.out.println("セキュリティを強化したパスワードを作成しました。こちらをお使いください");

        StringBuilder sb = new StringBuilder(password);
        sb.reverse();

        System.out.println("強力なパスワードは「" + sb.toString() + "」です。");
    }
}

