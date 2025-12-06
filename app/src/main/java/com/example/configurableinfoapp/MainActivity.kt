package com.example.configurableinfoapp

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.configurableinfoapp.ui.theme.ConfigurableInfoAppTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
// load config from assets
        ConfigManager.loadConfig(this)
        val config = ConfigManager.getConfig()
        setContentView(R.layout.activity_main)
// AppBar
        val toolbar =
            findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.top_app_bar)
        toolbar.title = config.appBar.title
        toolbar.setBackgroundColor(Color.parseColor(config.appBar.backgroundColor))
        toolbar.setTitleTextColor(Color.parseColor(config.appBar.titleColor))
// RecyclerView
        val rv = findViewById<RecyclerView>(R.id.recycler_view)
        rv.layoutManager = LinearLayoutManager(this)
// Build components from config
        val comps: MutableList<ComponentConfig> =
            config.components.toMutableList()
// If no components provided, add sample
        if (comps.isEmpty()) {
            comps.add(ComponentConfig(type = "card", title = "About Us",
                description = "This app shows configurable UI using a JSON in assets.",
                heightDp = null))
            comps.add(ComponentConfig(type = "grid", title = "Services", tiles
            = listOf("Design","Dev","QA","Cloud","AI","Support")))
        }
        rv.adapter = InfoAdapter(this, comps)
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ConfigurableInfoAppTheme {
        Greeting("Android")
    }
}