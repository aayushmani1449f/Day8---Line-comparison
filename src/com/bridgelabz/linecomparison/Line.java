package com.bridgelabz.linecomparison;

public final class Line {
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
}
