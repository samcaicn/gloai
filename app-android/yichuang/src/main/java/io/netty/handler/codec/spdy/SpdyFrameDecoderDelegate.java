package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface SpdyFrameDecoderDelegate {
    void readDataFrame(int i2, boolean z, ByteBuf byteBuf);

    void readFrameError(String str);

    void readGoAwayFrame(int i2, int i3);

    void readHeaderBlock(ByteBuf byteBuf);

    void readHeaderBlockEnd();

    void readHeadersFrame(int i2, boolean z);

    void readPingFrame(int i2);

    void readRstStreamFrame(int i2, int i3);

    void readSetting(int i2, int i3, boolean z, boolean z2);

    void readSettingsEnd();

    void readSettingsFrame(boolean z);

    void readSynReplyFrame(int i2, boolean z);

    void readSynStreamFrame(int i2, int i3, byte b2, boolean z, boolean z2);

    void readWindowUpdateFrame(int i2, int i3);
}
