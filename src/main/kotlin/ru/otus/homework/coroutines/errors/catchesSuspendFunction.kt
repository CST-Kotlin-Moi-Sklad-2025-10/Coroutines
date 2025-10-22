package ru.otus.homework.coroutines.errors

import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.runBlocking
import ru.otus.homework.coroutines.log

fun main(): Unit = runBlocking {
    try {
        badFunction()
    } catch (e: Throwable) {
        ensureActive()
        log { "Caught exception: $e" }
    }
    log { "We're done!" }
}
