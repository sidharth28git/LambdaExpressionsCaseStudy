package com.crimsonlogic.lambdaexp;

import com.crimsonlogic.Interfaces.AreaCalculations.CalcCircleArea;
import com.crimsonlogic.Interfaces.AreaCalculations.CalcRectangleArea;
import com.crimsonlogic.Interfaces.AreaCalculations.CalcTriangleArea;

import java.util.Scanner;

public class AreaImpl {
    Scanner sc = new Scanner(System.in);
    String choice = sc.nextLine();


    public CalcCircleArea circle=(double radius)->{
        return (Math.PI*radius*radius);
    };
    public CalcRectangleArea rectangle=(double length, double breadth)->{
        return (length*breadth);
    };
    public CalcTriangleArea triangle=(double base, double height)->{
        return (0.5*base*height);
    };
}
