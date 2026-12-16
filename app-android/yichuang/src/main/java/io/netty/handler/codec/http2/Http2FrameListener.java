package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface Http2FrameListener {
    int onDataRead(ChannelHandlerContext channelHandlerContext, int i2, ByteBuf byteBuf, int i3, boolean z);

    void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i2, long j2, ByteBuf byteBuf);

    void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i2, Http2Headers http2Headers, int i3, short s2, boolean z, int i4, boolean z2);

    void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i2, Http2Headers http2Headers, int i3, boolean z);

    void onPingAckRead(ChannelHandlerContext channelHandlerContext, long j2);

    void onPingRead(ChannelHandlerContext channelHandlerContext, long j2);

    void onPriorityRead(ChannelHandlerContext channelHandlerContext, int i2, int i3, short s2, boolean z);

    void onPushPromiseRead(ChannelHandlerContext channelHandlerContext, int i2, int i3, Http2Headers http2Headers, int i4);

    void onRstStreamRead(ChannelHandlerContext channelHandlerContext, int i2, long j2);

    void onSettingsAckRead(ChannelHandlerContext channelHandlerContext);

    void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings);

    void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b2, int i2, Http2Flags http2Flags, ByteBuf byteBuf);

    void onWindowUpdateRead(ChannelHandlerContext channelHandlerContext, int i2, int i3);
}
