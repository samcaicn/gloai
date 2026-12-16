package org.chromium.components.content_capture;

import WV.AbstractC0292Lg;
import android.graphics.Rect;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ContentCaptureFrame extends AbstractC0292Lg {
    public final String d;
    public final String e;
    public final String f;

    public ContentCaptureFrame(long j, String str, int i, int i2, int i3, int i4, String str2, String str3) {
        super(j, new Rect(i, i2, i3 + i, i4 + i2));
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    public static ContentCaptureFrame createContentCaptureFrame(long j, String str, int i, int i2, int i3, int i4, String str2, String str3) {
        return new ContentCaptureFrame(j, str, i, i2, i3, i4, str2, str3);
    }

    @Override // WV.AbstractC0292Lg
    public final String a() {
        return this.e;
    }

    @Override // WV.AbstractC0292Lg
    public final String toString() {
        return super.toString() + " Url:" + this.d + " Title:" + this.e;
    }
}
