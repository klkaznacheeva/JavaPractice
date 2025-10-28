import java.util.function.Predicate;
public class PredicateExamples {
    public static final Predicate<String> NOT_NULL = s -> s != null;
    public static final Predicate<String> NOT_EMPTY = s -> s != null && !s.isEmpty();
    public static final Predicate<String> STARTS_J_OR_N_ENDS_A =
            s -> s != null && (s.startsWith("J") || s.startsWith("N")) && s.endsWith("A");
    public static final Predicate<String> NOT_NULL_AND_NOT_EMPTY = NOT_NULL.and(NOT_EMPTY);

}
