package com.app.theaterseatselection

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.app.theaterseatselection.ui.theme.TheaterSeatSelectionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TheaterSeatSelectionTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TheaterScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

fun createTheater(): Theater {
    val rows = mutableListOf<List<Seat>>()
    val rowA = mutableListOf<Seat>()
    for (i in 1..10) {
        rowA.add(Seat(id = "A$i", row = "A", number = i, status = SeatStatus.AVAILABLE))
    }
    rowA.add(4, Seat(id = "A_GAP", row = "A", number = 0, status = SeatStatus.GAP))
    rows.add(rowA)

    val rowB = mutableListOf<Seat>()
    for (i in 1..10) {
        rowB.add(Seat(id = "B$i", row = "B", number = i, status = SeatStatus.AVAILABLE))
    }
    rowB.add(5, Seat(id = "B_GAP", row = "B", number = 0, status = SeatStatus.GAP))
    rowB.add(Seat(id = "B$11", row = "B", number = 11, status = SeatStatus.AVAILABLE))
    rows.add(rowB)

    return Theater(rows)
}

@Composable
fun TheaterScreen(modifier: Modifier = Modifier) {
    var theater by remember { mutableStateOf(createTheater()) }

    Column(modifier = modifier) {
        theater.rows.forEach { row ->
            Row {
                row.forEach { seat ->
                    SeatView(seat = seat) {
                        val newRows = theater.rows.map { row ->
                            row.map { currentSeat ->
                                if (currentSeat.id == seat.id) {
                                    val newStatus = when (currentSeat.status) {
                                        SeatStatus.AVAILABLE -> SeatStatus.SELECTED
                                        SeatStatus.SELECTED -> SeatStatus.AVAILABLE
                                        else -> currentSeat.status
                                    }
                                    currentSeat.copy(status = newStatus)
                                } else {
                                    currentSeat
                                }
                            }
                        }
                        theater = theater.copy(rows = newRows)
                    }
                }
            }
        }
    }
}

@Composable
fun SeatView(seat: Seat, onSeatClick: () -> Unit) {
    val painter = when (seat.status) {
        SeatStatus.AVAILABLE -> painterResource(id = R.drawable.ic_seat_available)
        SeatStatus.SELECTED -> painterResource(id = R.drawable.ic_seat_selected)
        SeatStatus.BOOKED -> painterResource(id = R.drawable.ic_seat_booked)
        SeatStatus.GAP -> null
    }

    if (painter != null) {
        Image(
            painter = painter,
            contentDescription = "Seat ${seat.row}${seat.number}",
            modifier = Modifier.clickable(onClick = onSeatClick)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TheaterScreenPreview() {
    TheaterSeatSelectionTheme {
        TheaterScreen()
    }
}
