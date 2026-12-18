package io.github.winicius2003.sondaweb.core.model;

import java.net.URI;
import java.util.List;
import java.util.Objects;

public record AuditReport(URI url, List<Finding> findings) {
    public AuditReport {
        Objects.requireNonNull(url);
        findings = List.copyOf(findings);
    }
}
