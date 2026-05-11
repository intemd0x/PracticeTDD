package com.github.johnnysc.practicetdd

import android.util.Log

interface Parser {

    fun parse(raw: String): List<Any>


    class Base(private val delimiter: String) : Parser {

        init {
            if (delimiter.isEmpty()) {
                throw IllegalStateException("Delimiter is empty")
            }
        }
        override fun parse(raw: String): List<Any> {
            if (raw.trim().isEmpty()) {
                return emptyList()
            }
            val resultList = mutableListOf<Any>()


            val list = raw.split(delimiter)
            list.forEach { text ->
                resultList.add(parseValue(text))
            }

            return resultList

        }

        private fun parseValue(value: String): Any {
            val long = value.toLongOrNull()
            if (long != null) {
                val result =  when (long) {
                    in Byte.MIN_VALUE..Byte.MAX_VALUE -> long.toByte()
                    in Short.MIN_VALUE..Short.MAX_VALUE -> long.toShort()
                    in Int.MIN_VALUE..Int.MAX_VALUE -> long.toInt()
                    else -> long
                }
                print("result = $result\n")
                return result
            }

            val double = value.toDoubleOrNull()
            if (double != null) {
                val float = double.toFloat()
                return if (float.toDouble() == double) float else double
            }

            if (value.length == 1) {
                print("value = ${value[0]}")
                return value[0]
            }
            if (value.equals("true", ignoreCase = true)) return true
            if (value.equals("false", ignoreCase = true) ) return false




            return value
        }
    }
}