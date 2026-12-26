package io.micronaut.graal.graalpy.docs

// tag::class[]
import io.micronaut.context.annotation.Bean

@Bean
class DocExample(dealerService: DealerService):

  def play(): Array[Any] =
    val cards = dealerService.shuffle(Array(1, 2, 3))
    // ...
    cards
// end::class[]
