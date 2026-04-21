package com.bridgelabz.linecomparison;

import java.util.Objects;

public final class Line implements Comparable<Line> {
    private final Point startPoint;
    private final Point endPoint;

    public Line(Point startPoint, Point endPoint) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
    }

    public double length() {
        int xDifference = endPoint.getXCoordinate() - startPoint.getXCoordinate();
        int yDifference = endPoint.getYCoordinate() - startPoint.getYCoordinate();
        return Math.sqrt((xDifference * xDifference) + (yDifference * yDifference));
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Line otherLine)) {
            return false;
        }
        return Double.compare(length(), otherLine.length()) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(length());
    }

    @Override
    public int compareTo(Line otherLine) {
        return Double.compare(length(), otherLine.length());
    }
}
