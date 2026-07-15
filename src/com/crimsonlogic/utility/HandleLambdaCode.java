package com.crimsonlogic.utility;

import com.crimsonlogic.lambdaexp.AreaImpl;
import com.crimsonlogic.lambdaexp.CalculatorImpl;
import com.crimsonlogic.lambdaexp.StringHandlingImpl;

public class HandleLambdaCode{

    public void HandlingLambdaCodes(){

        System.out.println("-------Calculator-------");

        CalculatorImpl cal = new CalculatorImpl();
        cal.c.Calculate(10,5);

        System.out.println("-------Area Calculations-------");

        AreaImpl area = new AreaImpl();
        System.out.println("Circle Area: "+area.circle.getCircleArea(6));
        System.out.println("Rectangle Area: "+area.rectangle.getRectArea(10,4));
        System.out.println("Triangle Area: "+area.triangle.getTriangleArea(5,3));

        System.out.println("--------String Operations--------");
        StringHandlingImpl stringhandling = new StringHandlingImpl();
        stringhandling.shm.getStringHandling("Sidharth", "Bharath");





    }
}

