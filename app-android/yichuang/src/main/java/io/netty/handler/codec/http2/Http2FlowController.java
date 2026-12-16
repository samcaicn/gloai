package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface Http2FlowController {
    void channelHandlerContext(ChannelHandlerContext channelHandlerContext);

    void incrementWindowSize(Http2Stream http2Stream, int i2);

    int initialWindowSize();

    void initialWindowSize(int i2);

    int windowSize(Http2Stream http2Stream);
}
