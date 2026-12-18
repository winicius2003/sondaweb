package io.github.winicius2003.sondaweb.core.rule;

import io.github.winicius2003.sondaweb.core.model.Finding;
import io.github.winicius2003.sondaweb.core.model.PageSnapshot;
import java.util.List;

public interface AuditRule {
    List<Finding> evaluate(PageSnapshot page);
}
