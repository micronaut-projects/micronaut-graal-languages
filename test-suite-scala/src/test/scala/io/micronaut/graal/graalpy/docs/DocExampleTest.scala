package io.micronaut.graal.graalpy.docs

import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import scala.compiletime.uninitialized

@MicronautTest(startApplication = false)
class DocExampleTest:

  @Inject
  var example: DocExample = uninitialized

  @Test
  def testDealerService(): Unit =
    assertEquals(Set(1, 2, 3), example.play().toSet)
