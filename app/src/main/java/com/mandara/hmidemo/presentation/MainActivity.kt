package com.mandara.hmidemo.presentation

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mandara.hmidemo.ui.theme.HmiDemoTheme
import dagger.hilt.android.AndroidEntryPoint
import androidx.activity.viewModels

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<DataClientViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel.init()
        enableEdgeToEdge()
        setContent {
            HmiDemoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val isTrueOrFalse = viewModel.data.collectAsState().value
                    ToggleButtonComposable(
                        isChecked = isTrueOrFalse,
                        onCheckedChange = {
                            viewModel.updateData(it)
                        }
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(javaClass.simpleName, "onDestroy: service unbind")
        viewModel.unbindService()
    }
}

@Composable
fun ToggleButtonComposable(
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 50.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        Text(modifier = Modifier.
            padding(top = 10.dp), text = "Remote Toggle")
        Spacer(modifier = Modifier.width(15.dp))
        Switch(
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HmiDemoTheme {
        ToggleButtonComposable(isChecked = true, onCheckedChange = {})
    }
}