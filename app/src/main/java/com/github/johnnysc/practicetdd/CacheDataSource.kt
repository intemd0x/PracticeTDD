package com.github.johnnysc.practicetdd

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

interface CacheDataSource {
    fun data(): List<SimpleData>
    fun add(item: SimpleData)

    class Timed(val now: Now, val lifeTimeMillis: Long): CacheDataSource  {

        private val dataList: MutableMap<Long, SimpleData> = mutableMapOf()
        override fun data(): List<SimpleData> {
            //todo remove old items
            dataList
                .filterKeys { timestamp ->
                    now.now() - timestamp <= lifeTimeMillis
                }
                .values
                .toList()


            return dataList
                .filterKeys { timestamp ->
                    now.now() - timestamp <= lifeTimeMillis
                }
                .values
                .toList()
        }


        override fun add(item: SimpleData) {
            dataList[now.now()] = item
        }

    }
}


interface Now {

    fun now(): Long
}