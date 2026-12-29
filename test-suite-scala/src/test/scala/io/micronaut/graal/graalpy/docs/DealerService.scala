package io.micronaut.graal.graalpy.docs

// tag::class[]
import io.micronaut.graal.graalpy.annotations.GraalPyModule

@GraalPyModule("dealer") // <1>
trait DealerService:
  def shuffle(cards: Array[Any]): Array[Any] // <2>
// end::class[]
