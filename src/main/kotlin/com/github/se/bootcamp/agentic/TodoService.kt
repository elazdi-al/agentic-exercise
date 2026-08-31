package com.github.se.bootcamp.agentic

import java.time.LocalDateTime

/** Business logic over scheduled todos. */
class TodoService {

    private fun overlaps(a: ScheduledTodo, b: ScheduledTodo): Boolean =
        a.start < b.end && b.start < a.end

    private fun isActive(todo: ScheduledTodo): Boolean =
        todo.status != Status.ARCHIVED && todo.start < todo.end

    private fun candidates(todos: List<ScheduledTodo>): List<ScheduledTodo> =
        todos.filter(::isActive).sortedWith(compareBy<ScheduledTodo> { it.start }.thenBy { it.id })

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
        val sorted = candidates(todos)
        val result = mutableListOf<Pair<ScheduledTodo, ScheduledTodo>>()
        for (i in sorted.indices) {
            for (j in i + 1 until sorted.size) {
                if (overlaps(sorted[i], sorted[j])) {
                    result.add(sorted[i] to sorted[j])
                }
            }
        }
        return result
    }

    /**
     * Returns true if the half-open range `[start, end)` overlaps no non-archived todo.
     *
     * A zero-length range (`start == end`) is always free. Uses the same overlap
     * semantics as [conflicts].
     */
    fun isFree(todos: List<ScheduledTodo>, start: LocalDateTime, end: LocalDateTime): Boolean {
        if (start >= end) return true
        val query = ScheduledTodo(id = "", title = "", start = start, end = end, status = Status.CREATED)
        return candidates(todos).none { overlaps(it, query) }
    }
}
