package io.github.winicius2003.sondaweb.core.rule;

import io.github.winicius2003.sondaweb.core.model.Finding;
import io.github.winicius2003.sondaweb.core.model.PageSnapshot;
import io.github.winicius2003.sondaweb.core.model.Severity;
import java.util.List;

public final class PageTitleRule implements AuditRule {
    @Override
    public List<Finding> evaluate(PageSnapshot page) {
        if (!page.title().isBlank()) {
            return List.of();
        }
        return List.of(new Finding("page-title", Severity.MEDIUM, "Missing page title"));
    }
}
