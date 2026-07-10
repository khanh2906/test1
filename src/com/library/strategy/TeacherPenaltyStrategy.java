package com.library.strategy;

public class TeacherPenaltyStrategy implements PenaltyStrategy {

    @Override
    public double calculatePenalty(long overdueDays) {

        return overdueDays * 2000;

    }

}