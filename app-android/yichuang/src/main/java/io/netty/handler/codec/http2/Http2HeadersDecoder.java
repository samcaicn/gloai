package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface Http2HeadersDecoder {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface Configuration {
        long maxHeaderListSize();

        void maxHeaderListSize(long j2, long j3);

        long maxHeaderListSizeGoAway();

        long maxHeaderTableSize();

        void maxHeaderTableSize(long j2);
    }

    Configuration configuration();

    Http2Headers decodeHeaders(int i2, ByteBuf byteBuf);
}
