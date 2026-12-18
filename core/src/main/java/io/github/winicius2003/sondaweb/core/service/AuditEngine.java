package io.github.winicius2003.sondaweb.core.service;

import io.github.winicius2003.sondaweb.core.model.AuditReport;
import io.github.winicius2003.sondaweb.core.port.PageCollector;
import io.github.winicius2003.sondaweb.core.rule.AuditRule;
import java.net.URI;
import java.util.List;
import java.util.Objects;

public final class AuditEngine {
    private final PageCollector collector;
    private final List<AuditRule> rules;

    public AuditEngine(PageCollector collector, List<AuditRule> rules) {
        this.collector = Objects.requireNonNull(collector);
        this.rules = List.copyOf(rules);
    }

    public AuditReport audit(URI url) {
        var page = collector.collect(Objects.requireNonNull(url));
        var findings = rules.stream()
                .flatMap(rule -> rule.evaluate(page).stream())
                .toList();
        return new AuditReport(page.url(), findings);
    }
}
