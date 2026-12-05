package com.subjunctify

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SupabaseTest {
    private val card = ReviewCard("ca-a1-001", Mode.LISTEN, 3, 7, 2.0999999999999996, 1_796_252_400_000)

    @Test
    fun cardsRoundTripThroughJson() {
        val json = JSONObject(cardToJson(card).toString())
        assertEquals("2026-12-02T23:00:00Z", json.getString("due_at"))
        assertEquals(card, cardFromJson(json))
    }

    @Test
    fun roundsRoundTripThroughJson() {
        val round = LessonRound("ca-ara-lesson-01", Mode.TRANSLATE, 1_794_048_693_740)
        assertEquals(round, roundFromJson(JSONObject(roundToJson(round).toString())))
    }

    @Test
    fun timestampsAsPostgrestWritesThemAreRead() {
        assertEquals(1_795_250_304_561, millisOf("2026-11-21T08:38:24.561+00:00"))
        assertEquals(1_795_250_304_561, millisOf("2026-11-21T08:38:24.561123+00:00"))
        assertEquals(1_796_515_200_000, millisOf("2026-12-06T00:00:00+00:00"))
    }

    @Test
    fun easeRoundedByPostgrestStillMatches() {
        assertTrue(card.matchesRemote(card.copy(ease = 2.1)))
        assertFalse(card.matchesRemote(card.copy(ease = 1.9)))
        assertFalse(card.matchesRemote(card.copy(repetitions = 4)))
    }
}
