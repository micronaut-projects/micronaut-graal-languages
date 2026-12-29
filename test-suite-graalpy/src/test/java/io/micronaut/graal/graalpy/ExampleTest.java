package io.micronaut.graal.graalpy;

import io.micronaut.json.JsonMapper;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

@MicronautTest(startApplication = false)
public class ExampleTest {
    @Inject JsonMapper jsonMapper;

    @Test
    void testDeserializeNestedSerdeableRecord() throws IOException {
        byte[] json = """
            {
              "fileName": "review.txt",
              "sentiment": {
                "positive": 0.75,
                "neutral": 0.2,
                "negative": 0.05,
                "compound": 0.91,
                "label": "positive"
              }
            }
            """.getBytes(StandardCharsets.UTF_8);

        SentimentAnalysis analysis = jsonMapper.readValue(json, SentimentAnalysis.class);

        assertEquals("review.txt", analysis.fileName());
        assertEquals("positive", analysis.sentiment().label());
        assertEquals(0.91, analysis.sentiment().compound());
    }
}
