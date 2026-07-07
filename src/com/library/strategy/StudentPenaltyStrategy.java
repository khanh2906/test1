package com.library.strategy;

public class StudentPenaltyStrategy implements PenaltyStrategy {

    @Override
    public double calculatePenalty(long daysOverdue) {

        return daysOverdue * 5000;

    }

}