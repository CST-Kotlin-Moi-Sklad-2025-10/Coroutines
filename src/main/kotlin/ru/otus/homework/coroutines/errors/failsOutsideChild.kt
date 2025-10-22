package ru.otus.homework.coroutines.errors

import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import ru.otus.homework.coroutines.log

fun main(): Unit = runBlocking {
    try {
        val job = launch {
            badFunction()
        }
        job.join()
    } catch (e: Throwable) {
        ensureActive()
        log { "Caught exception: $e" }
    }
    log { "We're done!" }
}
