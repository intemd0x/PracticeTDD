package com.github.johnnysc.practicetdd

import kotlin.IllegalStateException

interface Validation {

    fun isValid(text: String): Result

    class Password(val numbersCount: Int = 0, val specialSignsCount: Int = 0, val upperCaseLettersCount: Int = 0, val lowerCaseLettersCount: Int = 0, val minLength: Int = 1) : Validation {

        init {

            if (minLength <= 0 || numbersCount < 0 || specialSignsCount < 0 || upperCaseLettersCount < 0 || lowerCaseLettersCount < 0 ) {
                throw IllegalStateException()
            }

        }

        override fun isValid(text: String): Result {
            if (text.length < minLength) {
                return Result.MinLengthInsufficient(minLength = minLength)
            }
            var upperCase = 0
            var lowerCase = 0
            var number = 0
            var special = 0
            text.forEach { c ->
                if (c.isDigit()){
                    number++
                    return@forEach
                }
                if (!c.isLetter()) {
                    special++
                    return@forEach
                }
                if (c.isUpperCase()) {
                    upperCase++
                }
                if (c.isLowerCase()){
                    lowerCase++
                }




            }

            if (upperCase < upperCaseLettersCount) {
                return Result.UpperCaseLettersCountInsufficient(upperCaseLettersCount = upperCaseLettersCount)
            }
            if (lowerCase < lowerCaseLettersCount) {
                return Result.LowerCaseLettersCountInsufficient(lowerCaseLettersCount = lowerCaseLettersCount)
            }
            if (special < specialSignsCount){
                return Result.SpecialSignsInsufficient(specialSignsCount = specialSignsCount)
            }
            if (number < numbersCount){
                return Result.NumbersCountInsufficient(numbersCount = numbersCount)
            }
            return Result.Valid
        }
    }

    sealed class Result() {
        object Valid : Result()
        data class MinLengthInsufficient(val minLength: Int) : Result()
        data class SpecialSignsInsufficient(val specialSignsCount: Int) : Result()
        data class UpperCaseLettersCountInsufficient(val upperCaseLettersCount: Int) : Result()
        data class LowerCaseLettersCountInsufficient(val lowerCaseLettersCount: Int) : Result()
        data class NumbersCountInsufficient(val numbersCount: Int) : Result()
    }
}