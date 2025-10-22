package ru.otus.homework.coroutines.errors

import kotlinx.coroutines.delay
import ru.otus.homework.coroutines.log


internal suspend fun badFunction() {
    log { "About to fail..." }
    delay(100)
    throw RuntimeException("Bad function!")
}