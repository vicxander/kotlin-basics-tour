package learn

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

// TOPIC 7: Coroutines - suspend functions, async/await, launch, structured
// concurrency, Flow

// suspend: can pause without blocking a thread
suspend fun fetchUser(id: Int): String {
    delay(100)
    return "user$id"
}

// Cold Flow: nothing runs until someone collects it
fun ticker(): Flow<Int> = flow {
    for (i in 1..3) {
        delay(50)
        emit(i)
    }
}

fun coroutinesDemo() {
    println("== Coroutines ==")

    // runBlocking bridges regular code into the coroutine world (for demos/tests)
    runBlocking {
        // async runs in parallel and returns a Deferred; awaitAll waits for all
        val users = listOf(1, 2, 3).map { id -> async { fetchUser(id) } }.awaitAll()
        println(users)

        // launch: fire-and-forget work, join waits for it to finish
        val job = launch {
            repeat(2) {
                println("tick $it")
                delay(10)
            }
        }
        job.join()

        // Flow operators work like collection operators, but asynchronously
        ticker()
            .map { it * 10 }
            .collect { println("flow value $it") }

        // coroutineScope: children must finish before the scope returns
        coroutineScope {
            launch { println("child A") }
            launch { println("child B") }
        }
        println("all children done")
    }
}
