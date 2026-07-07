package com.library.strategy;

public class TeacherPenaltyStrategy implements PenaltyStrategy {

    @Override
    public double calculatePenalty(long daysOverdue) {

        return daysOverdue * 2000;

    }

}