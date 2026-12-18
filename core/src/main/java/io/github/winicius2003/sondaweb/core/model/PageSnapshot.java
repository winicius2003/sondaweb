package io.github.winicius2003.sondaweb.core.model;

import java.net.URI;
import java.util.Objects;

public record PageSnapshot(URI url, String title) {
    public PageSnapshot {
        Objects.requireNonNull(url);
        title = Objects.requireNonNullElse(title, "");
    }
}
