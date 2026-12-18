package io.github.winicius2003.sondaweb.core.service;

import io.github.winicius2003.sondaweb.core.model.PageSnapshot;
import io.github.winicius2003.sondaweb.core.rule.PageTitleRule;
import org.junit.jupiter.api.Test;
import java.net.URI;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AuditEngineTest {
    private final URI url = URI.create("https://example.com");

    @Test
    void reportsMissingTitle() {
        var engine = new AuditEngine(uri -> new PageSnapshot(uri, ""), List.of(new PageTitleRule()));
        var report = engine.audit(url);
        assertEquals(url, report.url());
        assertEquals(1, report.findings().size());
        assertEquals("page-title", report.findings().getFirst().ruleId());
    }

    @Test
    void acceptsPageWithTitle() {
        var engine = new AuditEngine(uri -> new PageSnapshot(uri, "Example"), List.of(new PageTitleRule()));
        assertTrue(engine.audit(url).findings().isEmpty());
    }
}
