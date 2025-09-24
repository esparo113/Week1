//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
package Exec;

import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("정수를 입력하세요! :");
        int n =  sc.nextInt();

        if( n % 2 == 0 ) {
            System.out.println("짝수! :");
        } else{
            System.out.println("홀수! :");
        }
    }
}