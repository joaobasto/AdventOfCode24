package org.example.Day2602;

import org.example.AbstractSolver;
import org.example.Day6.Guard;
import org.example.Day6.PositionData;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Day2602Solver extends AbstractSolver {


    @Override
    protected long createSolutionExercise1(BufferedReader br) throws IOException {
        long result = 0L;
        char[] characters = br.readLine().toCharArray();
        Map<Character, Long> stepByColor = new HashMap<>();
        //oygbvr
        stepByColor.put('o', 1L);
        stepByColor.put('y', 2L);
        stepByColor.put('g', 3L);
        stepByColor.put('b', 4L);
        stepByColor.put('v', 5L);
        stepByColor.put('r', 6L);
        Character currentColor = 'r';
        for (long x = 0; x < characters.length; x++) {
            if (characters[Math.toIntExact(x)] == currentColor) {
                result = result + 6;
            }
            else if(stepByColor.get(currentColor) > stepByColor.get(characters[Math.toIntExact(x)])) {
                result = result + 6 - stepByColor.get(currentColor) + stepByColor.get(characters[Math.toIntExact(x)]);
            } else {
                result = result + stepByColor.get(characters[Math.toIntExact(x)]) - stepByColor.get(currentColor);
            }
            currentColor = characters[Math.toIntExact(x)];
        }
        return result;
    }

    @Override
    protected long createSolutionExercise2(BufferedReader br) throws IOException {
        long result = 0L;
        char[] characters = br.readLine().toCharArray();
        Map<Character, Long> stepByColor = new HashMap<>();
        //oygbvr
        stepByColor.put('o', 1L);
        stepByColor.put('y', 2L);
        stepByColor.put('g', 3L);
        stepByColor.put('b', 4L);
        stepByColor.put('v', 5L);
        stepByColor.put('r', 6L);
        Character currentColor = 'r';
        Map<Character, Long> quantityByColor = new HashMap<>();
        for (long x = 0; x < characters.length; x++) {
            quantityByColor.putIfAbsent(characters[Math.toIntExact(x)], 0L);
            quantityByColor.put(characters[Math.toIntExact(x)],
                    quantityByColor.get(characters[Math.toIntExact(x)]) + 1);
        }
        while (!quantityByColor.isEmpty()) {
            Character nextColor = null;
            Long maxSteps = 0L;
            for (Character color : quantityByColor.keySet()) {
                long steps = calculateSteps(stepByColor, currentColor, color);
                if (steps > maxSteps) {
                    maxSteps = steps;
                    nextColor = color;
                }
            }


            currentColor = nextColor;
            result = result + maxSteps;
            quantityByColor.put(nextColor, quantityByColor.get(nextColor) - 1);
            if (quantityByColor.get(nextColor) == 0L) {
                quantityByColor.remove(nextColor);
            }
        }
        return result;
    }

    private long calculateSteps(Map<Character, Long> stepByColor, Character currentColor, Character color) {
        if (color == currentColor) {
            return 6;
        }
        else if(stepByColor.get(currentColor) > stepByColor.get(color)) {
            return 6 - stepByColor.get(currentColor) + stepByColor.get(color);
        } else {
            return stepByColor.get(color) - stepByColor.get(currentColor);
        }
    }
}
