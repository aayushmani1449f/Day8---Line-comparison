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

        LOGGER.log(Level.INFO, "Welcome to Line Comparison Computation Program");
        LOGGER.log(Level.INFO, "Computed line length is: {0}", firstLine.length());
    }
}
