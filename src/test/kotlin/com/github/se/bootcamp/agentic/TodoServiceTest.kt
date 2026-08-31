package com.github.se.bootcamp.agentic

import java.time.LocalDateTime
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Acceptance tests for [TodoService.conflicts] and [TodoService.isFree].
 * These pin the exact boundary semantics. The implementation must pass them.
 */
class TodoServiceTest {

    private val service = TodoService()
    private val base: LocalDateTime = LocalDateTime.of(2026, 1, 15, 9, 0)

    private fun at(minute: Long) = base.plusMinutes(minute)

    private fun st(
        id: String,
        start: Long,
        end: Long,
        status: Status = Status.CREATED,
    ) = ScheduledTodo(id = id, title = "todo-$id", start = at(start), end = at(end), status = status)

    // --- conflicts ---

    @Test
    fun emptyListHasNoConflicts() {
        assertEquals(emptyList(), service.conflicts(emptyList()))
    }

    @Test
    fun disjointTodosDoNotConflict() {
        val a = st("a", 0, 10)
        val b = st("b", 20, 30)
        assertEquals(emptyList(), service.conflicts(listOf(a, b)))
    }

    @Test
    fun overlappingTodosConflict() {
        val a = st("a", 0, 10)
        val b = st("b", 5, 15)
        assertEquals(listOf(a to b), service.conflicts(listOf(a, b)))
    }

    @Test
    fun backToBackTodosDoNotConflict() {
        val a = st("a", 0, 10)
        val b = st("b", 10, 20)
        assertEquals(emptyList(), service.conflicts(listOf(a, b)))
    }

    @Test
    fun containedTodoConflicts() {
        val outer = st("a", 0, 30)
        val inner = st("b", 10, 20)
        assertEquals(listOf(outer to inner), service.conflicts(listOf(outer, inner)))
    }

    @Test
    fun zeroLengthTodoNeverConflicts() {
        val point = st("a", 10, 10)
        val span = st("b", 0, 20)
        assertEquals(emptyList(), service.conflicts(listOf(point, span)))
    }

    @Test
    fun archivedTodosAreExcluded() {
        val a = st("a", 0, 10)
        val b = st("b", 5, 15, status = Status.ARCHIVED)
        assertEquals(emptyList(), service.conflicts(listOf(a, b)))
    }

    @Test
    fun pairIsOrderedEarlierFirst() {
        val late = st("a", 10, 20) // id 'a' but starts later
        val early = st("b", 0, 15)
        assertEquals(listOf(early to late), service.conflicts(listOf(late, early)))
    }

    @Test
    fun sameStartTieBrokenById() {
        val y = st("y", 0, 10)
        val x = st("x", 0, 10)
        assertEquals(listOf(x to y), service.conflicts(listOf(y, x)))
    }

    @Test
    fun eachPairAppearsOnce() {
        val a = st("a", 0, 10)
        val b = st("b", 5, 15)
        assertEquals(1, service.conflicts(listOf(a, b)).size)
    }

    @Test
    fun resultSortedByFirstStartThenId() {
        val a = st("a", 0, 10)
        val b = st("b", 5, 15) // conflicts with a
        val c = st("c", 100, 110)
        val d = st("d", 105, 115) // conflicts with c
        assertEquals(listOf(a to b, c to d), service.conflicts(listOf(c, d, a, b)))
    }

    @Test
    fun oneTodoCanConflictWithSeveral() {
        val long = st("a", 0, 100)
        val m = st("b", 10, 20)
        val n = st("c", 30, 40)
        assertEquals(listOf(long to m, long to n), service.conflicts(listOf(long, m, n)))
    }

    // --- isFree ---

    @Test
    fun isFreeWhenNoOverlap() {
        val a = st("a", 0, 10)
        assertTrue(service.isFree(listOf(a), at(20), at(30)))
    }

    @Test
    fun isNotFreeWhenOverlap() {
        val a = st("a", 0, 10)
        assertFalse(service.isFree(listOf(a), at(5), at(15)))
    }

    @Test
    fun isFreeIgnoresArchived() {
        val a = st("a", 0, 10, status = Status.ARCHIVED)
        assertTrue(service.isFree(listOf(a), at(5), at(15)))
    }

    @Test
    fun isFreeForBackToBackWindow() {
        val a = st("a", 0, 10)
        assertTrue(service.isFree(listOf(a), at(10), at(20)))
    }

    @Test
    fun zeroLengthWindowIsAlwaysFree() {
        val a = st("a", 0, 20)
        assertTrue(service.isFree(listOf(a), at(10), at(10)))
    }
}
