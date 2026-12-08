package com.example.calculator;
import java.math.BigDecimal;
import java.math.MathContext;
public final class Engine {
 public static BigDecimal calculate(BigDecimal a, BigDecimal b, String op) {
  switch(op) {
   case "+": return a.add(b);
   case "-": return a.subtract(b);
   case "×": return a.multiply(b);
   case "÷": return a.divide(b, MathContext.DECIMAL128);
   default: throw new IllegalArgumentException(op);
  }
 }
}
