package com.github.johnnysc.practicetdd

import java.util.LinkedList

interface MyStack<T> {
    fun pop() : T

    fun push(item: T)

    class  FIFO<T>(val maxCount: Int) : MyStack<T>{

        private val items = LinkedList<T>()
        init {
            if (maxCount <= 0) {
                throw IllegalStateException()
            }
        }
        override fun pop(): T {
            if (items.isEmpty()) {
                throw IllegalStateException()
            }
            val result =  items.first()
            items.removeFirst()
            return result
        }

        override fun push(item: T) {
            if (items.size == maxCount) {
                throw IllegalStateException("Stack overflow exception, maximum is $maxCount")
            }

            items.addLast(item)
        }


    }

    class  LIFO<T>(val maxCount: Int) : MyStack<T>{


        private val items = LinkedList<T>()
        init {
            if (maxCount <= 0) {
                throw IllegalStateException()
            }
        }
        override fun pop(): T {
            if (items.isEmpty()) {
                throw IllegalStateException()
            }
            val result =  items.last()
            items.removeLast()
            return result
        }

        override fun push(item: T) {
            if (items.size == maxCount) {
                throw IllegalStateException("Stack overflow exception, maximum is $maxCount")
            }
            items.addLast(item)
        }



    }
}