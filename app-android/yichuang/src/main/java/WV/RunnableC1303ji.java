package WV;

import org.chromium.base.Callback;
import org.chromium.components.webauthn.WebauthnBrowserBridge;
import org.chromium.content_public.browser.RenderFrameHost;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ji, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1303ji implements Runnable {
    public final /* synthetic */ C1431li a;
    public final /* synthetic */ RenderFrameHost b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ KJ e;
    public final /* synthetic */ String f;
    public final /* synthetic */ byte[] g;
    public final /* synthetic */ byte[] h;
    public final /* synthetic */ R4 i;
    public final /* synthetic */ C1756qn j;
    public final /* synthetic */ boolean k;

    public /* synthetic */ RunnableC1303ji(C1431li c1431li, RenderFrameHost renderFrameHost, boolean z, boolean z2, KJ kj, String str, byte[] bArr, byte[] bArr2, R4 r4, C1756qn c1756qn, boolean z3) {
        this.a = c1431li;
        this.b = renderFrameHost;
        this.c = z;
        this.d = z2;
        this.e = kj;
        this.f = str;
        this.g = bArr;
        this.h = bArr2;
        this.i = r4;
        this.j = c1756qn;
        this.k = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        final C1431li c1431li = this.a;
        WebauthnBrowserBridge g = c1431li.j.f.g();
        if (!this.c && !this.d) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = z;
        final C1756qn c1756qn = this.j;
        final boolean z3 = this.k;
        final KJ kj = this.e;
        final String str = this.f;
        final byte[] bArr = this.g;
        final byte[] bArr2 = this.h;
        final R4 r4 = this.i;
        Callback callback = new Callback() { // from class: WV.ki
            @Override // org.chromium.base.Callback
            /* renamed from: onResult */
            public final void a(Object obj) {
                C1431li c1431li2 = C1431li.this;
                c1431li2.j.d = ((Boolean) obj).booleanValue();
                c1431li2.j.c(kj, str, bArr, bArr2, r4, c1756qn, z3);
            }
        };
        g.a();
        J.N.VJOOZ(2, g.a, this.b, callback, z2);
    }
}
