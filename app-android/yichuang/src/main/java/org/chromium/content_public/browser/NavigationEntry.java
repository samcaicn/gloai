package org.chromium.content_public.browser;

import android.graphics.Bitmap;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NavigationEntry {
    public final GURL a;
    public final GURL b;
    public final String c;
    public final Bitmap d;
    public final boolean e;

    public NavigationEntry(GURL gurl, GURL gurl2, String str, Bitmap bitmap, boolean z) {
        this.a = gurl;
        this.b = gurl2;
        this.c = str;
        this.d = bitmap;
        this.e = z;
    }
}
