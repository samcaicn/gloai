package com.tencent.liteav.videoconsumer.decoder;

import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.util.LiteavLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class ExternalDecodeFactoryManager {
    private static p a;

    public static synchronized boolean a() {
        synchronized (ExternalDecodeFactoryManager.class) {
            p pVar = a;
            if (pVar == null) {
                return false;
            }
            long a2 = pVar.a();
            if (a2 == 0) {
                return false;
            }
            a.a(a2);
            return true;
        }
    }

    @CalledByNative
    public static synchronized long createH265Decoder() {
        synchronized (ExternalDecodeFactoryManager.class) {
            p pVar = a;
            if (pVar == null) {
                return 0L;
            }
            return pVar.a();
        }
    }

    @CalledByNative
    public static synchronized void destroyH265Decoder(long j) {
        synchronized (ExternalDecodeFactoryManager.class) {
            p pVar = a;
            if (pVar == null) {
                LiteavLog.w("ExternalDecodeFactoryManager", "DestroyHevcDecoder sDecoderFactory is null: ".concat(String.valueOf(j)));
            } else {
                pVar.a(j);
            }
        }
    }

    public static synchronized void a(p pVar) {
        synchronized (ExternalDecodeFactoryManager.class) {
            a = pVar;
        }
    }
}
