package com.tencent.liteav.videoconsumer.decoder;

import com.tencent.liteav.videoconsumer.decoder.d;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class aa implements d.InterfaceC0021d {
    private static final aa a = new aa();

    private aa() {
    }

    public static d.InterfaceC0021d a() {
        return a;
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.d.InterfaceC0021d
    public final SpsInfo a(boolean z, ByteBuffer byteBuffer) {
        SpsInfo nativeDecodeSps = SpsInfo.nativeDecodeSps(z, byteBuffer);
        if (nativeDecodeSps == null) {
            nativeDecodeSps = new SpsInfo();
        }
        if (nativeDecodeSps.width <= 0 || nativeDecodeSps.height <= 0) {
            nativeDecodeSps.width = 720;
            nativeDecodeSps.height = 1280;
        }
        return nativeDecodeSps;
    }
}
