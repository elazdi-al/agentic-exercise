package com.github.se.bootcamp.agentic

import java.time.LocalDateTime

/** The lifecycle status of a todo. */
enum class Status {
    CREATED,
    STARTED,
    ENDED,
    ARCHIVED,
}

/**
 * A todo with a scheduled time range `[start, end)`.
 *
 * @property id unique identifier
 * @property title short human-readable title
 * @property start start of the scheduled range (inclusive)
 * @property end end of the scheduled range (exclusive); `end >= start`, and `end == start` means zero length
 * @property status lifecycle status; ARCHIVED todos are never scheduled against
 */
data class ScheduledTodo(
    val id: String,
    val title: String,
    val start: LocalDateTime,
    val end: LocalDateTime,
    val status: Status,
)
