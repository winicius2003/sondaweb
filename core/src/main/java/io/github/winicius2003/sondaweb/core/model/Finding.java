package io.github.winicius2003.sondaweb.core.model;

import java.util.Objects;

public record Finding(String ruleId, Severity severity, String evidence) {
    public Finding {
        Objects.requireNonNull(ruleId);
        Objects.requireNonNull(severity);
        Objects.requireNonNull(evidence);
    }
}
