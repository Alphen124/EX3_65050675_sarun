/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ex3_sarun_65050675;

/**
 *
 * @author Panuw
 */
public class LiveScoreDisplay implements ScoreListener {
    private String name;

    public LiveScoreDisplay(String name) {
        this.name = name;
    }

    @Override
    public void scoreChanged(ScoreEvent event) {
        System.out.println(name + " live result: " + event.getScore());
    }
}
