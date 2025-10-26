package com.wagnerleodoro.finapp

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Operations(
    val isDebit: Boolean,
    val description: String,
    val value: Double
): Parcelable
