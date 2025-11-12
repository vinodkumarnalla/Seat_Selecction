package com.app.theaterseatselection

enum class SeatStatus {
    AVAILABLE,
    SELECTED,
    BOOKED,
    GAP
}

data class Seat(
    val id: String = "",
    val row: String,
    val number: Int,
    var status: SeatStatus
)

data class Theater(
    val rows: List<List<Seat>>
)
