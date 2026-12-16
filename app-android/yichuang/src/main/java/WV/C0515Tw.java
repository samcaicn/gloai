package WV;

import android.os.Parcel;
import com.google.android.gms.common.Feature;
import com.google.android.gms.safebrowsing.internal.SafeBrowsingRequest;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Tw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0515Tw extends AbstractC0406Pr {
    public static final D2 l = new D2("SafeBrowsing.API", new Object(), new Object());

    public final ET d(String str, List list, int i) {
        final SafeBrowsingRequest safeBrowsingRequest = new SafeBrowsingRequest(str, list, i);
        C1927tT b = C1927tT.b();
        b.c = 32901;
        b.b = new Feature[]{AbstractC0583Wm.a};
        b.a = false;
        b.d = new SK() { // from class: WV.Pw
            @Override // WV.SK
            public final void accept(Object obj, Object obj2) {
                C0515Tw c0515Tw = C0515Tw.this;
                BinderC0463Rw binderC0463Rw = new BinderC0463Rw(0, (C2183xT) obj2);
                InterfaceC0331Mu interfaceC0331Mu = (InterfaceC0331Mu) ((WL) obj).m();
                ((VL) c0515Tw.e).getClass();
                C0280Ku c0280Ku = (C0280Ku) interfaceC0331Mu;
                Parcel n = c0280Ku.n();
                AbstractC0367Oe.b(n, safeBrowsingRequest);
                n.writeString("AIzaSyDilkmWdiwxQBQnAap6hbchryy4RWcECLg");
                AbstractC0367Oe.c(n, binderC0463Rw);
                n.writeInt(1);
                c0280Ku.w(n, 2);
            }
        };
        return b(0, b.a());
    }
}
