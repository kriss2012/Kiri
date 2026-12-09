package com.kriss2012.kiri.frontdesk

import com.kriss2012.kiri.core.frontdesk.DeskWords

/** 测试用:什么原话都认,原样交出(测的不是核对的时候用)。 */
object AnyWords : DeskWords {
    override fun said(fragment: String): String = fragment
    override fun saidNow(fragment: String): String = fragment
}
