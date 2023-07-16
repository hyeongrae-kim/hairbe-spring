package com.example.hairbackend.domain.report.entity.comparator;

import com.example.hairbackend.application.report.dto.HairStyleScore;

import java.util.Comparator;

public class HairStyleScoreComparator implements Comparator<HairStyleScore> {
    @Override
    public int compare(HairStyleScore o1, HairStyleScore o2) {
        if(o1.getScore() > o2.getScore()) return 1;
        else if(o1.getScore() < o2.getScore()) return -1;
        return 0;
    }
}
