package io.github.winicius2003.sondaweb.core.port;

import io.github.winicius2003.sondaweb.core.model.PageSnapshot;
import java.net.URI;

public interface PageCollector {
    PageSnapshot collect(URI url);
}
