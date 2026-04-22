package codeberg.bmonty.scorecat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import codeberg.bmonty.scorecat.ui.ScoreCatApp
import codeberg.bmonty.scorecat.ui.theme.ScoreCatTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScoreCatTheme {
                ScoreCatApp()
            }
        }
    }
}
