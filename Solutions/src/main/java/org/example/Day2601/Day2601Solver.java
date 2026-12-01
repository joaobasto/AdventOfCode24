package org.example.Day2601;

import org.example.AbstractSolver;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Day2601Solver extends AbstractSolver {


    @Override
    protected long createSolutionExercise1(BufferedReader br) throws IOException {
        String line;
        List<Long> values = new ArrayList<>();
        while ((line = br.readLine()) != null) {
            values.add(Long.valueOf(line));
        }
        Map<Long, Long> countByValue = values.stream().collect(groupingBy(Function.identity(), counting()));
        List<Map.Entry<Long, Long>> list = new ArrayList<>(countByValue.entrySet());
        list.sort( Map.Entry.<Long, Long>comparingByValue().reversed());
        return list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey();
    }

    @Override
    protected long createSolutionExercise2(BufferedReader br) throws IOException {
        String line;
        List<Long> values = new ArrayList<>();
        while ((line = br.readLine()) != null) {
            values.add(Long.valueOf(line));
        }
        Map<Long, Long> countByValue = values.stream().collect(groupingBy(Function.identity(), counting()));
        List<Map.Entry<Long, Long>> list = new ArrayList<>(countByValue.entrySet());
        list.sort( Map.Entry.<Long, Long>comparingByValue());
        return list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey();
    }
}
