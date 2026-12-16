package io.netty.handler.ssl;

import javax.net.ssl.SSLSession;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface OpenSslSession extends SSLSession {
    void handshakeFinished();

    void tryExpandApplicationBufferSize(int i2);
}
