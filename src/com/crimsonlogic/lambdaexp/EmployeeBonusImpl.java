package com.crimsonlogic.lambdaexp;

import com.crimsonlogic.Interfaces.BonusCalculate.BonusCalculator;

public class EmployeeBonusImpl {
    BonusCalculator bonus = (double salary)->{
        return (0.15 * salary);
    };
}
