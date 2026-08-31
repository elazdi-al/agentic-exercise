package com.github.se.bootcamp.agentic

import java.time.LocalDateTime

/** Business logic over scheduled todos. */
class TodoService {

    /**
     * Returns every pair of todos whose scheduled ranges overlap.
     *
     * Ranges are half-open `[start, end)`: two todos conflict when
     * `aStart < bEnd && bStart < aEnd`. Back-to-back todos (`aEnd == bStart`)
     * do NOT conflict.
     *
     * Rules:
     * - ARCHIVED todos never conflict (excluded).
     * - Zero-length todos (`start == end`) never conflict.
     * - No todo conflicts with itself.
     * - Each conflicting pair appears once as `(earlier, later)` ordered by start,
     *   ties broken by id ascending.
     * - The returned list is sorted by `first.start`, then `first.id`, then `second.id`.
     *
     * See README.md for the full specification.
     */
    fun conflicts(todos: List<ScheduledTodo>): List<Pair<ScheduledTodo, ScheduledTodo>> {
        TODO("Not implemented yet: this is the feature to implement")
    }

    /**
     * Returns true if the half-open range `[start, end)` overlaps no non-archived todo.
     *
     * A zero-length range (`start == end`) is always free. Uses the same overlap
     * semantics as [conflicts].
     */
    fun isFree(todos: List<ScheduledTodo>, start: LocalDateTime, end: LocalDateTime): Boolean {
        TODO("Not implemented yet: this is the feature to implement")
    }
}
