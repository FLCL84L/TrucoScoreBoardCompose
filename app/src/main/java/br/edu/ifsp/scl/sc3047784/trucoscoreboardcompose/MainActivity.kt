package br.edu.ifsp.scl.sc3047784.trucoscoreboardcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3047784.trucoscoreboardcompose.ui.theme.TrucoScoreBoardComposeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            TrucoScoreBoardComposeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    ScoreBoard(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ScoreBoard(
    modifier: Modifier = Modifier
) {

    var team1Score by remember {
        mutableIntStateOf(0)
    }

    var team2Score by remember {
        mutableIntStateOf(0)
    }

    var pointsToAdd by remember {
        mutableIntStateOf(1)
    }

    val gameFinished = team1Score >= 12 || team2Score >= 12

    // True when either team is on hand 11
    val hand11 = team1Score == 11 || team2Score == 11

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Scores
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            // Team 1
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                TeamScore(
                    teamName = "Team 1",
                    score = team1Score
                )

                Button(
                    onClick = {
                        if (!gameFinished) {
                            team1Score += pointsToAdd
                            pointsToAdd = 1
                        }
                    },
                    enabled = !gameFinished,
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    Text("Team 1 +$pointsToAdd")
                }
            }

            // Team 2
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                TeamScore(
                    teamName = "Team 2",
                    score = team2Score
                )

                Button(
                    onClick = {
                        if (!gameFinished) {
                            team2Score += pointsToAdd
                            pointsToAdd = 1
                        }
                    },
                    enabled = !gameFinished,
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    Text("Team 2 +$pointsToAdd")
                }
            }
        }

        // Hand 11 message
        if (hand11 && !gameFinished) {

            val teamOnHand11 = if (team1Score == 11) {
                "Team 1"
            } else {
                "Team 2"
            }

            Text(
                text = "$teamOnHand11 is on hand 11!",
                fontSize = 24.sp,
                modifier = Modifier.padding(top = 24.dp)
            )
        }

        // Truco button
        Button(
            onClick = {
                pointsToAdd = when (pointsToAdd) {
                    1 -> 3
                    3 -> 6
                    6 -> 9
                    9 -> 12
                    else -> 1
                }
            },
            enabled = !gameFinished && !hand11,
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text("Truco! ($pointsToAdd)")
        }

        // Winner message
        if (gameFinished) {

            val winner = if (team1Score >= 12) {
                "Team 1"
            } else {
                "Team 2"
            }

            Text(
                text = "$winner won!",
                fontSize = 28.sp,
                modifier = Modifier.padding(top = 32.dp)
            )
        }

        // Reset button - always visible
        Button(
            onClick = {
                team1Score = 0
                team2Score = 0
                pointsToAdd = 1
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Reset Game")
        }
    }
}

@Composable
fun TeamScore(
    teamName: String,
    score: Int
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = teamName,
            fontSize = 24.sp
        )

        Text(
            text = score.toString(),
            fontSize = 48.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ScoreBoardPreview() {
    TrucoScoreBoardComposeTheme {
        ScoreBoard()
    }
}
