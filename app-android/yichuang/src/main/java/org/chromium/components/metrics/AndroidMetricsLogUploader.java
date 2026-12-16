package org.chromium.components.metrics;

import WV.C2295zD;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AndroidMetricsLogUploader {
    public static volatile C2295zD a;

    public static int uploadLog(byte[] bArr, boolean z) {
        C2295zD c2295zD = a;
        if (z) {
            return c2295zD.a(bArr);
        }
        if (c2295zD != null) {
            return c2295zD.a(bArr);
        }
        return 404;
    }
}
