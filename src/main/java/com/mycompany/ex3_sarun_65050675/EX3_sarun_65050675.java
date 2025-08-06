/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ex3_sarun_65050675;

/**
 *
 * @author Panuw
 */
import java.util.Scanner;

public class EX3_sarun_65050675 {
    public static void main(String[] args) {
        ScoreSource source = new ScoreSource();

        
        LiveScoreDisplay display1 = new LiveScoreDisplay("");
        LiveScoreDisplay display2 = new LiveScoreDisplay("");

        
        source.addScoreListener(display1);
        source.addScoreListener(display2);

        Scanner scanner = new Scanner(System.in);
        String input;

        while (true) {
            System.out.print("Enter Score ");
            input = scanner.nextLine();

            if (input.trim().isEmpty()) {
                break; 
            }

            source.setScoreLine(input);
        }

        System.out.println("End Program");
    }
}
