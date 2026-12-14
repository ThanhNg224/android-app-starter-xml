package com.example.androidcorebase.sample.demo.presentation.state

import com.example.androidcorebase.sample.demo.domain.model.DemoWeather

data class DemoUiState(
    val count: Int = 0,
    val counterReady: Boolean = false,
    val weather: DemoWeatherState = DemoWeatherState.Loading,
    val previousWeather: DemoWeather? = null,
    val pendingMessages: List<PendingDemoMessage> = emptyList(),
)
