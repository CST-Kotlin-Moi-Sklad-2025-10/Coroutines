package ru.otus.homework.coroutines.errors

import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import ru.otus.homework.coroutines.log

fun main(): Unit = runBlocking {
    val job = launch {
        try {
            badFunction()
        } catch (e: Throwable) {
            ensureActive()
            log { "Caught exception: $e" }
        }
    }
    job.join()
    log { "We're done!" }
}
