package io.netty.handler.codec.http2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface StreamByteDistributor {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface StreamState {
        boolean hasFrame();

        long pendingBytes();

        Http2Stream stream();

        int windowSize();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface Writer {
        void write(Http2Stream http2Stream, int i2);
    }

    boolean distribute(int i2, Writer writer);

    void updateDependencyTree(int i2, int i3, short s2, boolean z);

    void updateStreamableBytes(StreamState streamState);
}
