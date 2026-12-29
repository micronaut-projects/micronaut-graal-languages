package io.micronaut.graal.graalpy.docs;

import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

@MicronautTest(startApplication = false)
class DocExampleTest {

    @Inject
    DocExample example;

    @Test
    void testDealerService() {
        assertEquals(Set.of(1, 2, 3), Set.of(example.play()));
    }
}
