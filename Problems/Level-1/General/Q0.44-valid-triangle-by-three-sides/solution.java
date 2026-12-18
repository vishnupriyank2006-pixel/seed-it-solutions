/**
 * Problem: Q0.44 - Valid Triangle by Three Sides
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt(),b=sc.nextInt(),c=sc.nextInt();
        if(a+b>c&&b+c>a&&a+c>b)
          System.out.print("Valid");
      else
          System.out.print("Not Valid");
    }
}
