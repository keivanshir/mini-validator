package org.shirkoubian.miniValidator;

import org.junit.jupiter.api.Test;
import org.shirkoubian.miniValidator.annotations.NotNull;
import org.shirkoubian.miniValidator.metadata.MetadataProvider;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.assertSame;

class MetadataProviderTest {
    static class Sample {
        @NotNull
        private String value;
    }

    @Test
    void metadataIsCachedPerClass() {
        MetadataProvider provider = new MetadataProvider();
        assertSame(provider.getMetadata(Sample.class), provider.getMetadata(Sample.class));
    }

    @Test
    void cachedMetadataCanBeReadConcurrently() throws Exception {
        MetadataProvider provider = new MetadataProvider();
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            java.util.List<Future<Object>> futures = new java.util.ArrayList<>();
            for (int i = 0; i < 20; i++) futures.add(pool.submit(() -> provider.getMetadata(Sample.class)));
            Object first = futures.get(0).get();
            for (Future<Object> future : futures) assertSame(first, future.get());
        } finally {
            pool.shutdownNow();
        }
    }
}
