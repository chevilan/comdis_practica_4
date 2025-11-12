package org.example.calculator;

import jakarta.jws.WebService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;


@WebService(
        endpointInterface = "org.example.calculator.Calculator",
        serviceName = "Calculator"
)
public class CalculatorImpl implements Calculator {
    private static final Logger logger = LoggerFactory.getLogger(CalculatorImpl.class);

    @Override
    public int sum(int a, int b){
        return a + b;
    }
    @Override
    public int sub(int a, int b){
        return a - b;
    }
    @Override
    public int mul(int a, int b) {
        return a * b;
    }
    @Override
    public float div(int a, int b) {
        return (float) a / b;
    }
    @Override
    public int pow(int a, int b) {
        return (int) Math.pow(a, b);
    }
    @Override
    public float sqrt(int a) {
        return (float) Math.sqrt(a);
    }
    @Override
    public int max(List<Integer> a) {
        return Collections.<Integer>max(a).intValue();
    }
    @Override
    public int min(List<Integer> a) {
        return Collections.<Integer>min(a).intValue();
    }
    @Override
    public float mean(List<Integer> a) {
        int sum = 0;
        for (Integer integer : a) {
            sum += integer;
        }
        return (float) sum / (float) a.size();
    }
    @Override
    public float median(List<Integer> a) {
        Collections.sort(a);
        if (a.size() % 2 == 1)
            return a.get(a.size() / 2);
        int middle1 = a.get((int) a.size() / 2 - 1);
        int middle2 = a.get((int) a.size() / 2);
        return ((float) (middle1 + middle2) / 2);
    }
    @Override
    public int mode(List<Integer> a) {
        if (a == null || a.isEmpty()) {
            throw new IllegalArgumentException("La lista no puede estar vacía");
        }
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : a) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        int max = 0;
        for (int count : map.values()) {
            if (count > max) {
                max = count;
            }
        }
        int mode = Integer.MAX_VALUE;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == max && entry.getKey() < mode) {
                mode = entry.getKey();
            }
        }
        return mode;
    }


    @Override
    public float standDeviation(List<Integer> a) {
        float mean = mean(a);
        float sumaCuadrados = 0;
        for (var i : a) {
            sumaCuadrados += Math.pow(i - mean, 2);
        }
        return (float) Math.sqrt(sumaCuadrados / a.size());
    }
}
