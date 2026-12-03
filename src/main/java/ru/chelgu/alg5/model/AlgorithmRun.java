package ru.chelgu.alg5.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Результат работы алгоритма: псевдокод, шаги и итоговые данные. */
public final class AlgorithmRun {
    private final String name;
    private final List<String> pseudocode;
    private final List<Step> steps;
    private final String summary;
    private final Set<String> resultEdgeKeys;
    private final double resultValue;
    private final Map<String, Double> resultFlows;

    public AlgorithmRun(String name,
                        List<String> pseudocode,
                        List<Step> steps,
                        String summary,
                        Set<String> resultEdgeKeys,
                        double resultValue,
                        Map<String, Double> resultFlows) {
        this.name = name;
        this.pseudocode = List.copyOf(pseudocode);
        this.steps = List.copyOf(steps);
        this.summary = summary == null ? "" : summary;
        this.resultEdgeKeys = Collections.unmodifiableSet(new LinkedHashSet<>(resultEdgeKeys));
        this.resultValue = resultValue;
        this.resultFlows = Collections.unmodifiableMap(new LinkedHashMap<>(resultFlows));
    }

    public String getName() {
        return name;
    }

    public List<String> getPseudocode() {
        return pseudocode;
    }

    public List<Step> getSteps() {
        return steps;
    }

    public String getSummary() {
        return summary;
    }

    public Set<String> getResultEdgeKeys() {
        return resultEdgeKeys;
    }

    public double getResultValue() {
        return resultValue;
    }

    public Map<String, Double> getResultFlows() {
        return resultFlows;
    }

    public boolean hasResult() {
        return !summary.isBlank();
    }
}
