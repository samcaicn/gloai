package WV;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.chromium.components.ukm.UkmRecorder;
import org.chromium.components.webauthn.WebauthnBrowserBridge;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.content_public.browser.WebContents;
import org.chromium.mojo.system.MojoException;
import org.chromium.url.Origin;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class V4 implements InterfaceC1637ow {
    public final Context a;
    public final WebContents b;
    public final U4 c;
    public final RenderFrameHost d;
    public boolean e;
    public Origin f;
    public final Origin g;
    public C2235yH h;
    public N4 i;
    public L4 j;
    public C0013An k;
    public final HashSet l = new HashSet();
    public boolean m;
    public boolean n;

    public V4(Context context, WebContents webContents, U4 u4, RenderFrameHost renderFrameHost, Origin origin) {
        this.a = context;
        this.b = webContents;
        this.c = u4;
        this.d = renderFrameHost;
        this.f = renderFrameHost.h();
        this.g = origin;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.tR, WV.ZY] */
    public static ZY h(String str, boolean z) {
        ?? abstractC1925tR = new AbstractC1925tR(24);
        abstractC1925tR.b = str;
        abstractC1925tR.c = z;
        return abstractC1925tR;
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
        close();
    }

    public final void b() {
        if (this.e && this.j != null) {
            C0013An c0013An = this.k;
            C1495mi c1495mi = c0013An.g;
            int c = AbstractC2244yQ.c(c1495mi.h);
            if (c != 2) {
                if (c == 3) {
                    J.N.VJO(71, c1495mi.f.g().a, c1495mi.e.d);
                    c1495mi.h = 1;
                    c1495mi.b.a();
                }
            } else {
                c1495mi.h = 6;
                c1495mi.b.a();
            }
            int c2 = AbstractC2244yQ.c(c0013An.n);
            if (c2 != 1) {
                C2318za c2318za = c0013An.h;
                if (c2 != 2) {
                    if (c2 != 3) {
                        if (c2 == 4) {
                            c0013An.n = 6;
                            return;
                        }
                        return;
                    } else {
                        J.N.VJO(72, c0013An.g().a, c0013An.b.d);
                        c0013An.n = 1;
                        c2318za.c();
                        return;
                    }
                }
                c0013An.n = 6;
                c2318za.c();
                return;
            }
            c0013An.n = 7;
        }
    }

    public final boolean c() {
        if (Lr.a() >= 16890000 && I00.d(this.b)) {
            return true;
        }
        return false;
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        HashSet hashSet = this.l;
        hashSet.forEach(new Object());
        hashSet.clear();
        this.e = false;
        this.i = null;
        this.j = null;
        this.k = null;
    }

    public final boolean e() {
        if (Lr.a() >= 16890000) {
            if (I00.d(this.b) || Lr.a() >= 240700000) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i(KJ kj, L4 l4) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.e) {
            l4.c(1, null, null);
            return;
        }
        this.j = l4;
        this.e = true;
        if (this.h != null) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        this.m = kj.b;
        if (Lr.a() >= 16890000) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (I00.d(this.b) || Lr.a() >= 240700000)) {
            C0013An m = m();
            this.k = m;
            Origin origin = this.f;
            C2235yH c2235yH = this.h;
            R4 r4 = new R4(this);
            R4 r42 = new R4(this);
            R4 r43 = new R4(this);
            V4 v4 = m.b;
            m.c = r4;
            m.e = r42;
            m.f = r43;
            if (kj.d == null) {
                m.l(5);
                return;
            }
            m.n = 2;
            String str = kj.g;
            if (c2235yH == null) {
                z3 = false;
            }
            v4.d.e(str, origin, z3, new C1500mn(m, kj, origin, this.g, c2235yH));
            return;
        }
        w(17);
        t(5);
    }

    public final void k(final C0748b5 c0748b5) {
        final ArrayList arrayList = new ArrayList();
        arrayList.add(h("relatedOrigins", true));
        arrayList.add(h("hybridTransport", true));
        arrayList.add(h("passkeyPlatformAuthenticator", true));
        if (!c() && !e()) {
            arrayList.add(h("conditionalGet", false));
            arrayList.add(h("userVerifyingPlatformAuthenticator", false));
            c0748b5.d((ZY[]) arrayList.toArray(new ZY[0]));
            return;
        }
        m().j(new InterfaceC1957tx() { // from class: WV.S4
            @Override // WV.InterfaceC1957tx
            public final void a(boolean z) {
                boolean z2;
                V4 v4 = V4.this;
                boolean z3 = true;
                if (v4.c() && z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ZY h = V4.h("conditionalGet", z2);
                ArrayList arrayList2 = arrayList;
                arrayList2.add(h);
                if (!v4.e() || !z) {
                    z3 = false;
                }
                arrayList2.add(V4.h("userVerifyingPlatformAuthenticator", z3));
                c0748b5.d((ZY[]) arrayList2.toArray(new ZY[0]));
            }
        });
    }

    public final C0013An m() {
        C0013An c0013An = new C0013An(this);
        this.l.add(c0013An);
        return c0013An;
    }

    public final void n(M4 m4) {
        Q4 q4 = new Q4(0, m4);
        if (!e()) {
            q4.b(false);
        } else {
            m().j(new Q4(1, q4));
        }
    }

    public final void s(GJ gj, N4 n4) {
        Bundle bundle = null;
        if (this.e) {
            n4.a(1, null, null);
            return;
        }
        this.n = gj.s;
        this.i = n4;
        this.e = true;
        if (Lr.a() >= 16890000) {
            WebContents webContents = this.b;
            if (I00.d(webContents) || Lr.a() >= 240700000) {
                C0013An m = m();
                this.k = m;
                if (I00.d(webContents)) {
                    bundle = new Bundle();
                    bundle.putString("com.android.chrome.CHANNEL", "stable");
                    AbstractC1761qs.a(bundle, this.d);
                }
                Bundle bundle2 = bundle;
                Origin origin = this.f;
                C2235yH c2235yH = this.h;
                R4 r4 = new R4(this);
                R4 r42 = new R4(this);
                R4 r43 = new R4(this);
                V4 v4 = m.b;
                m.d = r4;
                m.e = r42;
                m.f = r43;
                v4.d.f(gj.b.b, origin, gj.s, new C2203xn(m, gj, bundle2, origin, this.g, c2235yH));
                return;
            }
        }
        w(17);
        t(5);
    }

    public final void t(Integer num) {
        WebauthnBrowserBridge webauthnBrowserBridge;
        if (!this.e) {
            return;
        }
        N4 n4 = this.i;
        if (n4 != null) {
            n4.a(num.intValue(), null, null);
        } else {
            L4 l4 = this.j;
            if (l4 != null) {
                l4.c(num.intValue(), null, null);
            }
        }
        C0013An c0013An = this.k;
        if (c0013An != null && (webauthnBrowserBridge = c0013An.k) != null) {
            long j = webauthnBrowserBridge.a;
            if (j != 0) {
                J.N.VJ(42, j);
                webauthnBrowserBridge.a = 0L;
            }
            c0013An.k = null;
        }
        this.e = false;
        this.i = null;
        this.j = null;
        this.k = null;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, org.chromium.components.ukm.UkmRecorder$Metric] */
    /* JADX WARN: Type inference failed for: r3v1, types: [org.chromium.components.ukm.UkmRecorder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, org.chromium.components.ukm.UkmRecorder$Metric] */
    public final void w(int i) {
        String str;
        String str2;
        int i2;
        WebContents webContents = this.b;
        if (webContents != null && I00.d(webContents)) {
            if (this.j != null) {
                str = "WebAuthn.SignCompletion";
                str2 = "SignCompletionResult";
            } else if (this.i != null) {
                str = "WebAuthn.RegisterCompletion";
                str2 = "RegisterCompletionResult";
            } else {
                return;
            }
            if (this.m) {
                i2 = 1;
            } else if (this.n) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            ?? obj = new Object();
            obj.a = webContents;
            if (obj.b == null) {
                obj.b = new ArrayList();
            }
            ArrayList arrayList = obj.b;
            ?? obj2 = new Object();
            obj2.a = str2;
            obj2.b = i;
            arrayList.add(obj2);
            if (obj.b == null) {
                obj.b = new ArrayList();
            }
            ArrayList arrayList2 = obj.b;
            ?? obj3 = new Object();
            obj3.a = "RequestMode";
            obj3.b = i2;
            arrayList2.add(obj3);
            if (!webContents.z()) {
                ArrayList arrayList3 = obj.b;
                J.N.VOOO(1, webContents, str, (UkmRecorder.Metric[]) arrayList3.toArray(new UkmRecorder.Metric[arrayList3.size()]));
            }
        }
    }
}
