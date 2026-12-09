package com.kriss2012.kiri.wechat

import com.kriss2012.kiri.channel.PreparedInboundImage
import com.kriss2012.kiri.channel.prepareInboundImage
import com.kriss2012.kiri.core.cap.wechat.WechatDownloadedImage

internal fun prepareWechatImage(image: WechatDownloadedImage): PreparedWechatImage =
    prepareInboundImage(image.bytes, image.extension)
