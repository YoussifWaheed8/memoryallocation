package com.mycompany.memoryallocationjava;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author acer
 */


public class Hole {
    int start;
    int size;

    public Hole(int start, int size) {
        this.start = start;
        this.size = size;
    }

    public int getEnd() {
        return start + size;
    }
}
