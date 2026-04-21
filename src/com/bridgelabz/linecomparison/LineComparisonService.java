package com.bridgelabz.linecomparison;

public final class LineComparisonService {

    public boolean hasEqualLength(Line firstLine, Line secondLine) {
        return firstLine.equals(secondLine);
    }

    public int compareLength(Line firstLine, Line secondLine) {
        return firstLine.compareTo(secondLine);
    }
}
