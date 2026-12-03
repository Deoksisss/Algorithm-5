package ru.chelgu.alg5.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Один шаг визуализации. Шаг полностью описывает состояние холста,
 * поэтому шаги можно листать назад без повторного выполнения алгоритма.
 */
public final class Step {
    public record Variable(String name, String value) {
    }

    /** Дуга остаточной сети для дополнительного слоя визуализации. */
    public record ResidualArc(String from, String to, double residual, boolean reverse) {
    }

    private final String title;
    private final String description;
    private final String banner;
    private final String log;
    private final int codeLine;
    private final Map<String, NodeVisual> nodeVisuals;
    private final Map<String, EdgeVisual> edgeVisuals;
    private final Map<String, String> nodeBadges;
    private final Map<String, String> edgeLabels;
    private final List<Variable> variables;
    private final String[] tableHeaders;
    private final List<String[]> tableRows;
    private final List<ResidualArc> residualArcs;
    private final String footnote;

    private Step(Builder builder) {
        this.title = builder.title;
        this.description = builder.description;
        this.banner = builder.banner;
        this.log = builder.log;
        this.codeLine = builder.codeLine;
        this.nodeVisuals = Collections.unmodifiableMap(new LinkedHashMap<>(builder.nodeVisuals));
        this.edgeVisuals = Collections.unmodifiableMap(new LinkedHashMap<>(builder.edgeVisuals));
        this.nodeBadges = Collections.unmodifiableMap(new LinkedHashMap<>(builder.nodeBadges));
        this.edgeLabels = Collections.unmodifiableMap(new LinkedHashMap<>(builder.edgeLabels));
        this.variables = List.copyOf(builder.variables);
        this.tableHeaders = builder.tableHeaders == null ? new String[0] : builder.tableHeaders.clone();
        List<String[]> rows = new ArrayList<>();
        for (String[] row : builder.tableRows) {
            rows.add(row.clone());
        }
        this.tableRows = List.copyOf(rows);
        this.residualArcs = List.copyOf(builder.residualArcs);
        this.footnote = builder.footnote;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getBanner() {
        return banner;
    }

    public String getLog() {
        return log;
    }

    public int getCodeLine() {
        return codeLine;
    }

    public Map<String, NodeVisual> getNodeVisuals() {
        return nodeVisuals;
    }

    public Map<String, EdgeVisual> getEdgeVisuals() {
        return edgeVisuals;
    }

    public Map<String, String> getNodeBadges() {
        return nodeBadges;
    }

    public Map<String, String> getEdgeLabels() {
        return edgeLabels;
    }

    public List<Variable> getVariables() {
        return variables;
    }

    public String[] getTableHeaders() {
        return tableHeaders.clone();
    }

    public List<String[]> getTableRows() {
        return tableRows;
    }

    public List<ResidualArc> getResidualArcs() {
        return residualArcs;
    }

    public String getFootnote() {
        return footnote;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String title = "";
        private String description = "";
        private String banner = "";
        private String log = "";
        private int codeLine = -1;
        private final Map<String, NodeVisual> nodeVisuals = new LinkedHashMap<>();
        private final Map<String, EdgeVisual> edgeVisuals = new LinkedHashMap<>();
        private final Map<String, String> nodeBadges = new LinkedHashMap<>();
        private final Map<String, String> edgeLabels = new LinkedHashMap<>();
        private final List<Variable> variables = new ArrayList<>();
        private String[] tableHeaders;
        private final List<String[]> tableRows = new ArrayList<>();
        private final List<ResidualArc> residualArcs = new ArrayList<>();
        private String footnote = "";

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder banner(String banner) {
            this.banner = banner;
            return this;
        }

        public Builder log(String log) {
            this.log = log;
            return this;
        }

        public Builder codeLine(int codeLine) {
            this.codeLine = codeLine;
            return this;
        }

        public Builder node(String id, NodeVisual visual) {
            if (id != null && visual != null) {
                nodeVisuals.put(id, visual);
            }
            return this;
        }

        public Builder nodes(Map<String, NodeVisual> nodes) {
            nodeVisuals.clear();
            nodeVisuals.putAll(nodes);
            return this;
        }

        public Builder edge(String key, EdgeVisual visual) {
            if (key != null && visual != null) {
                edgeVisuals.put(key, visual);
            }
            return this;
        }

        public Builder edges(Map<String, EdgeVisual> edges) {
            edgeVisuals.clear();
            edgeVisuals.putAll(edges);
            return this;
        }

        public Builder badge(String id, String text) {
            if (id != null && text != null && !text.isBlank()) {
                nodeBadges.put(id, text);
            }
            return this;
        }

        public Builder badges(Map<String, String> badges) {
            nodeBadges.clear();
            nodeBadges.putAll(badges);
            return this;
        }

        public Builder edgeLabel(String key, String text) {
            if (key != null && text != null) {
                edgeLabels.put(key, text);
            }
            return this;
        }

        public Builder edgeLabels(Map<String, String> labels) {
            edgeLabels.clear();
            edgeLabels.putAll(labels);
            return this;
        }

        public Builder variable(String name, String value) {
            variables.add(new Variable(name, value));
            return this;
        }

        public Builder variables(List<Variable> values) {
            variables.clear();
            variables.addAll(values);
            return this;
        }

        public Builder table(String[] headers, List<String[]> rows) {
            this.tableHeaders = headers == null ? null : headers.clone();
            this.tableRows.clear();
            if (rows != null) {
                for (String[] row : rows) {
                    this.tableRows.add(row.clone());
                }
            }
            return this;
        }

        public Builder residuals(List<ResidualArc> arcs) {
            this.residualArcs.clear();
            if (arcs != null) {
                this.residualArcs.addAll(arcs);
            }
            return this;
        }

        public Builder footnote(String footnote) {
            this.footnote = footnote == null ? "" : footnote;
            return this;
        }

        public Step build() {
            return new Step(this);
        }
    }
}
