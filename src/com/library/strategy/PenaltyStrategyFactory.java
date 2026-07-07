package com.library.strategy;

public class PenaltyStrategyFactory {

    public static PenaltyStrategy getStrategy(String role) {

        if (role.equalsIgnoreCase("TEACHER")) {

            return new TeacherPenaltyStrategy();

        }

        return new StudentPenaltyStrategy();
    }

}