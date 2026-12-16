package org.chromium.components.content_capture;

import WV.AbstractC0292Lg;
import android.graphics.Rect;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ContentCaptureData extends AbstractC0292Lg {
    public String d;

    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.components.content_capture.ContentCaptureData, java.lang.Object, WV.Lg] */
    public static ContentCaptureData createContentCaptureData(Object obj, long j, String str, int i, int i2, int i3, int i4) {
        ?? abstractC0292Lg = new AbstractC0292Lg(j, new Rect(i, i2, i3 + i, i4 + i2));
        abstractC0292Lg.d = str;
        if (obj != null) {
            AbstractC0292Lg abstractC0292Lg2 = (AbstractC0292Lg) obj;
            if (abstractC0292Lg2.c == null) {
                abstractC0292Lg2.c = new ArrayList();
            }
            abstractC0292Lg2.c.add(abstractC0292Lg);
        }
        return abstractC0292Lg;
    }

    @Override // WV.AbstractC0292Lg
    public final String a() {
        return this.d;
    }

    @Override // WV.AbstractC0292Lg
    public final String toString() {
        return super.toString() + " value:" + this.d;
    }
}
