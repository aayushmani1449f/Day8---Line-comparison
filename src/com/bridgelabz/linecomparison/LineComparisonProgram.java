package com.bridgelabz.linecomparison;

import java.util.logging.Level;
import java.util.logging.Logger;

public final class LineComparisonProgram {

    private static final Logger LOGGER = Logger.getLogger(LineComparisonProgram.class.getName());

    private LineComparisonProgram() {
    }

    public static void main(String[] args) {
        Point firstPoint = new Point(2, 1);
        Point secondPoint = new Point(5, 5);
        Line firstLine = new Line(firstPoint, secondPoint);
        Line secondLine = new Line(new Point(1, 1), new Point(4, 5));
        LineComparisonService lineComparisonService = new LineComparisonService();

        LOGGER.log(Level.INFO, "Welcome to Line Comparison Computation Program");
        LOGGER.log(Level.INFO, "Length of first line is: {0}", firstLine.length());
        LOGGER.log(Level.INFO, "Are both lines equal: {0}",
                lineComparisonService.hasEqualLength(firstLine, secondLine));
        LOGGER.log(Level.INFO, "Line comparison result (-1/0/1): {0}",
                lineComparisonService.compareLength(firstLine, secondLine));
    }
}
