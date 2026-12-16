package org.chromium.base;

import J.N;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class JniRepeatingCallback implements Callback {
    public final long a;

    public JniRepeatingCallback(long j) {
        this.a = j;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        long j = this.a;
        if (j != 0) {
            N.VJOZ(6, j, obj, true);
        }
    }
}
