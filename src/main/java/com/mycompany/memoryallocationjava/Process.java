package com.mycompany.memoryallocationjava;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author acer
 */
import java.util.ArrayList;

public class Process {

    String processName;
    ArrayList<Segment> segments;

    public Process(String processName) {

        this.processName = processName;
        this.segments = new ArrayList<>();
    }

    public void addSegment(Segment segment) {

        segments.add(segment);
    }
}
