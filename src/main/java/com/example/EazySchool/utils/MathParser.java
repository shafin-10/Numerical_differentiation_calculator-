package com.example.EazySchool.utils;


import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import java.util.function.Function;

public class MathParser {

    public static Function<Double, Double> parse(String expressionStr) {
        return (x) -> {
            Expression expression = new ExpressionBuilder(expressionStr)
                    .variable("x")
                    .build()
                    .setVariable("x", x);
            return expression.evaluate();
        };
    }
}
