package StreamAPI;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Basic {
    public static void main(String args[]) {

        /*
         * Notes here:
         * Predicates are functional interfaces that take an input and return a boolean
         * value.
         * Predicate<Integer> isEven = (num) -> num % 2 == 0;
         * 
         * System.out.println(isEven.test(5));
         * 
         */
        /*
         * Function
         * Function<Integer, Integer> square = (num) -> num * num;
         * System.out.println("Square of 5 is: " + square.apply(5));
         */

        /*
         * Represents an operation that accepts a single input argument and returns no
         * result.
         * Consumer<Integer> printSquare = (num) -> {
         * System.out.println("Square of " + num + " is: " + (num * num));
         * };
         * printSquare.accept(5);
         */

        /*
         * Represents a supplier of results.
         * 
         * <p>There is no requirement that a new or distinct result be returned each
         * time the supplier is invoked.
         * 
         * Supplier<Double> randomVaue = () -> Math.random();
         * System.out.println("Random value: " + randomVaue.get());
         * 
         */

    }
}
