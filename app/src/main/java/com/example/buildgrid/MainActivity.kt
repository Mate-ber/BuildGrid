package com.example.buildgrid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.buildgrid.data.DataSource
import com.example.buildgrid.model.Topic

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                coursesGrid(topics = DataSource.topics)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun topicGridItemPreview() {
    topicGridItem(
        topic = Topic(
            nameRes = R.string.architecture,
            courses = 58,
            imageRes = R.drawable.architecture
        )
    )
}

