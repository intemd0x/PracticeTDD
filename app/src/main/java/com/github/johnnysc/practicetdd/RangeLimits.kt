package com.github.johnnysc.practicetdd

interface RangeLimits {
    fun pair(number: Int): RangePair

    class Base(val list : List<Int>, ) : RangeLimits {

        override fun pair(number: Int): RangePair {
            if (list.isEmpty()) {
                return RangePair(Int.MIN_VALUE, Int.MAX_VALUE)
            }
            var min = Int.MIN_VALUE
            var max = Int.MAX_VALUE
            list.forEach {
                if (it < number) {
                    min = it
                } else if (it in (number + 1)..<max) {
                    max = it
                }
            }

            return RangePair(min, max)
        }

    }
}



data class RangePair(val left: Int, val right: Int)