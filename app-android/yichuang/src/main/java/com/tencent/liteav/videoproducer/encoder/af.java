package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaCodec;
import android.os.Looper;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.s;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class af implements Runnable {
    private final x a;

    private af(x xVar) {
        this.a = xVar;
    }

    public static Runnable a(x xVar) {
        return new af(xVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        final x xVar = this.a;
        LiteavLog.i(xVar.a, "signalEndOfStream");
        MediaCodec mediaCodec = xVar.d;
        if (mediaCodec != null) {
            try {
                mediaCodec.signalEndOfInputStream();
            } catch (Throwable th) {
                LiteavLog.e(xVar.a, "signalEndOfStream failed.", th);
            }
        }
        if (xVar.h == null) {
            com.tencent.liteav.base.util.s sVar = new com.tencent.liteav.base.util.s(Looper.myLooper(), new s.a(xVar) { // from class: com.tencent.liteav.videoproducer.encoder.z
                private final x a;

                {
                    this.a = xVar;
                }

                @Override // com.tencent.liteav.base.util.s.a
                public final void onTimeout() {
                    this.a.g();
                }
            });
            xVar.h = sVar;
            sVar.a(0, 30);
        }
    }
}
