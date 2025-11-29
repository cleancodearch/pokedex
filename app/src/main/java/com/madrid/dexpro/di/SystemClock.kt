package com.madrid.dexpro.di

import javax.inject.Inject

interface Clock {
    fun nowMillis(): Long
}

class SystemClock @Inject constructor() : Clock {
    override fun nowMillis() = System.currentTimeMillis()
}
