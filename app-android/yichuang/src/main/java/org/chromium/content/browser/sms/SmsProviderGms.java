package org.chromium.content.browser.sms;

import J.N;
import WV.AbstractC0406Pr;
import WV.AbstractC0635Ym;
import WV.AbstractC0721ah;
import WV.C0380Or;
import WV.C0458Rr;
import WV.C0619Xw;
import WV.C0704aQ;
import WV.C0898dQ;
import WV.C0962eQ;
import WV.C1092gQ;
import WV.C1927tT;
import WV.C2220y2;
import WV.ET;
import WV.InterfaceC2284z2;
import WV.SK;
import android.content.ContextWrapper;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.Feature;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SmsProviderGms {
    public final long a;
    public final int b;
    public final C0898dQ c;
    public final C1092gQ d;
    public WindowAndroid e;
    public Wrappers$SmsRetrieverClientWrapper f;

    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.ContextWrapper, WV.w10] */
    public SmsProviderGms(int i, long j, boolean z) {
        this.a = j;
        this.b = i;
        ?? contextWrapper = new ContextWrapper(AbstractC0721ah.a);
        if (z) {
            this.d = new C1092gQ(this, contextWrapper);
        }
        if (i == 0 || i == 1) {
            this.c = new C0898dQ(this, contextWrapper);
        }
        Log.i("cr_SmsProviderGms", "construction successfull " + this.d + ", " + this.c);
    }

    public static SmsProviderGms create(long j, int i) {
        boolean z;
        if (C0458Rr.d.b(AbstractC0721ah.a, 202990000) == 0) {
            z = true;
        } else {
            z = false;
        }
        return new SmsProviderGms(i, j, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [WV.Pr] */
    /* JADX WARN: Type inference failed for: r4v2, types: [WV.Pr] */
    public final Wrappers$SmsRetrieverClientWrapper a() {
        C0704aQ c0704aQ;
        Wrappers$SmsRetrieverClientWrapper wrappers$SmsRetrieverClientWrapper = this.f;
        if (wrappers$SmsRetrieverClientWrapper != null) {
            return wrappers$SmsRetrieverClientWrapper;
        }
        C2220y2 c2220y2 = InterfaceC2284z2.a;
        C0898dQ c0898dQ = this.c;
        C0619Xw c0619Xw = null;
        if (c0898dQ != null) {
            c0704aQ = new AbstractC0406Pr(c0898dQ.c, C0704aQ.l, c2220y2, C0380Or.c);
        } else {
            c0704aQ = null;
        }
        C1092gQ c1092gQ = this.d;
        if (c1092gQ != null) {
            c0619Xw = new AbstractC0406Pr(c1092gQ.c, C0619Xw.l, c2220y2, C0380Or.c);
        }
        Wrappers$SmsRetrieverClientWrapper wrappers$SmsRetrieverClientWrapper2 = new Wrappers$SmsRetrieverClientWrapper(c0704aQ, c0619Xw);
        this.f = wrappers$SmsRetrieverClientWrapper2;
        return wrappers$SmsRetrieverClientWrapper2;
    }

    public final void b(boolean z) {
        if (this.b != 2 && z) {
            return;
        }
        N.VJ(59, this.a);
    }

    public final void destroy() {
        C1092gQ c1092gQ = this.d;
        if (c1092gQ != null && !c1092gQ.b) {
            c1092gQ.b = true;
            c1092gQ.c.unregisterReceiver(c1092gQ);
        }
        C0898dQ c0898dQ = this.c;
        if (c0898dQ != null && !c0898dQ.b) {
            c0898dQ.b = true;
            c0898dQ.c.unregisterReceiver(c0898dQ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [WV.EG, java.lang.Object] */
    public final void listen(WindowAndroid windowAndroid, boolean z) {
        this.e = windowAndroid;
        C1092gQ c1092gQ = this.d;
        int i = this.b;
        if (c1092gQ != null && (!z || i != 1)) {
            final C0619Xw c0619Xw = c1092gQ.a.a().b;
            c0619Xw.getClass();
            C1927tT b = C1927tT.b();
            b.b = new Feature[]{AbstractC0635Ym.a};
            b.d = new SK() { // from class: WV.Uw
                @Override // WV.SK
                public final void accept(Object obj, Object obj2) {
                    C0619Xw.this.getClass();
                    BinderC0593Ww binderC0593Ww = new BinderC0593Ww((C2183xT) obj2);
                    C0565Vu c0565Vu = (C0565Vu) ((InterfaceC0617Xu) ((XP) obj).m());
                    Parcel n = c0565Vu.n();
                    AbstractC0367Oe.c(n, binderC0593Ww);
                    c0565Vu.w(n, 6);
                }
            };
            b.c = 1566;
            ET b2 = c0619Xw.b(1, b.a());
            b2.d(new C0962eQ(c1092gQ, z));
            b2.b(new C0962eQ(c1092gQ, z));
        }
        C0898dQ c0898dQ = this.c;
        if (c0898dQ != null && z && i != 2 && windowAndroid != null) {
            final C0704aQ c0704aQ = c0898dQ.a.a().a;
            c0704aQ.getClass();
            C1927tT b3 = C1927tT.b();
            b3.d = new SK() { // from class: WV.YP
                @Override // WV.SK
                public final void accept(Object obj, Object obj2) {
                    C0704aQ.this.getClass();
                    InterfaceC0617Xu interfaceC0617Xu = (InterfaceC0617Xu) ((XP) obj).m();
                    ZP zp = new ZP((C2183xT) obj2);
                    C0565Vu c0565Vu = (C0565Vu) interfaceC0617Xu;
                    Parcel n = c0565Vu.n();
                    n.writeString(null);
                    AbstractC0367Oe.c(n, zp);
                    c0565Vu.w(n, 2);
                }
            };
            b3.b = new Feature[]{AbstractC0635Ym.b};
            b3.c = 1568;
            c0704aQ.b(1, b3.a()).b(new Object());
        }
    }

    public final void setClientAndWindow(Wrappers$SmsRetrieverClientWrapper wrappers$SmsRetrieverClientWrapper, WindowAndroid windowAndroid) {
        this.f = wrappers$SmsRetrieverClientWrapper;
        this.e = windowAndroid;
        wrappers$SmsRetrieverClientWrapper.getClass();
    }
}
