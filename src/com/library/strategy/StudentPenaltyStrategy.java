package com.library.strategy;

public class StudentPenaltyStrategy implements PenaltyStrategy {

    @Override
    public double calculatePenalty(long overdueDays) {

        return overdueDays * 5000;

    }

}