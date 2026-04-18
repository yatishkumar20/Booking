package com.yatish.booking.data.extension

fun Double.round(decimals: Int): Double {
    return "%.${decimals}f".format(this).toDouble()
}
