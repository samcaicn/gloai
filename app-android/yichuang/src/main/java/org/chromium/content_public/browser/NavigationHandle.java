package org.chromium.content_public.browser;

import org.chromium.url.GURL;
import org.chromium.url.Origin;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class NavigationHandle {
    public boolean a;
    public boolean b;
    public int c;
    public GURL d;
    public GURL e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public WebContents k;

    public NavigationHandle(long j) {
    }

    public final void didFinish(GURL gurl, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, int i2, int i3, boolean z6, boolean z7, String str, boolean z8) {
        this.d = gurl;
        this.h = z;
        this.f = z2;
        this.i = z3;
        this.g = z4;
        this.c = i;
        this.j = i2;
    }

    public final void didRedirect(GURL gurl, boolean z) {
        this.d = gurl;
    }

    public final void didStart(GURL gurl, GURL gurl2, GURL gurl3, boolean z, boolean z2, boolean z3, Origin origin, int i, boolean z4, boolean z5, boolean z6, boolean z7, long j, boolean z8, boolean z9, boolean z10, String str, boolean z11, WebContents webContents) {
        this.d = gurl;
        this.e = gurl3;
        this.b = z2;
        this.a = z3;
        this.c = i;
        this.k = webContents;
    }

    public final void release() {
    }
}
