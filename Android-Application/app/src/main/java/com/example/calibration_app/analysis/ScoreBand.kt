package com.example.calibration_app.analysis

/* Three bands: green, orange, red */
enum class ScoreBand {
    SMOOTH, ATTENTIVE, HARSH;

    companion object {
        fun of(score: Int): ScoreBand = when {
            score >= 80 -> SMOOTH
            score >= 60 -> ATTENTIVE
            else -> HARSH
        }
    }
}
