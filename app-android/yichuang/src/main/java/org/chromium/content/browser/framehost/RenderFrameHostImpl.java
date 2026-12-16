package org.chromium.content.browser.framehost;

import J.N;
import WV.C1500mn;
import WV.C2203xn;
import org.chromium.content_public.browser.JavaScriptCallback;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.url.GURL;
import org.chromium.url.Origin;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RenderFrameHostImpl implements RenderFrameHost {
    public long a;
    public final RenderFrameHostDelegate b;

    public RenderFrameHostImpl(long j, RenderFrameHostDelegate renderFrameHostDelegate) {
        this.a = j;
        this.b = renderFrameHostDelegate;
        renderFrameHostDelegate.g(this);
    }

    public static RenderFrameHostImpl create(long j, RenderFrameHostDelegate renderFrameHostDelegate, boolean z, int i, int i2) {
        return new RenderFrameHostImpl(j, renderFrameHostDelegate);
    }

    public static RenderFrameHost.WebAuthSecurityChecksResults createWebAuthSecurityChecksResults(int i, boolean z) {
        return new RenderFrameHost.WebAuthSecurityChecksResults(i, z);
    }

    public static void onEvaluateJavaScriptResult(String str, JavaScriptCallback javaScriptCallback) {
        javaScriptCallback.a(str);
    }

    @Override // org.chromium.content_public.browser.RenderFrameHost
    public final RenderFrameHost b() {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return (RenderFrameHost) N.OJ(20, j);
    }

    @Override // org.chromium.content_public.browser.RenderFrameHost
    public final void c() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        N.VJ(55, j);
    }

    public final void clearNativePtr() {
        this.a = 0L;
        this.b.p(this);
    }

    @Override // org.chromium.content_public.browser.RenderFrameHost
    public final boolean d() {
        long j = this.a;
        if (j == 0) {
            return false;
        }
        return N.ZJ(27, j);
    }

    @Override // org.chromium.content_public.browser.RenderFrameHost
    public final void e(String str, Origin origin, boolean z, C1500mn c1500mn) {
        long j = this.a;
        if (j == 0) {
            c1500mn.a(new RenderFrameHost.WebAuthSecurityChecksResults(29, false));
        } else {
            N.VJOOOZ(3, j, str, origin, c1500mn, z);
        }
    }

    @Override // org.chromium.content_public.browser.RenderFrameHost
    public final void f(String str, Origin origin, boolean z, C2203xn c2203xn) {
        long j = this.a;
        if (j == 0) {
            c2203xn.a(new RenderFrameHost.WebAuthSecurityChecksResults(29, false));
        } else {
            N.VJOOOZ(4, j, str, origin, c2203xn, z);
        }
    }

    @Override // org.chromium.content_public.browser.RenderFrameHost
    public final GURL g() {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return (GURL) N.OJ(19, j);
    }

    public final long getNativePointer() {
        return this.a;
    }

    @Override // org.chromium.content_public.browser.RenderFrameHost
    public final Origin h() {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return (Origin) N.OJ(18, j);
    }
}
