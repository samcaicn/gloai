package WV;

import android.os.Parcel;
import com.google.android.gms.location.internal.LocationReceiver;
import com.google.android.gms.location.internal.LocationRequestUpdateData;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Mw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0333Mw implements SK {
    public C2023uz a;
    public boolean b = true;
    public final /* synthetic */ C0359Nw c;

    public C0333Mw(C0359Nw c0359Nw, C2023uz c2023uz, C0256Jw c0256Jw) {
        this.c = c0359Nw;
        this.a = c2023uz;
    }

    public final synchronized C2023uz a() {
        return this.a;
    }

    @Override // WV.SK
    public final void accept(Object obj, Object obj2) {
        C1895sz c1895sz;
        boolean z;
        C0388Oz c0388Oz = (C0388Oz) obj;
        C2183xT c2183xT = (C2183xT) obj2;
        synchronized (this) {
            c1895sz = this.a.c;
            z = this.b;
            C2023uz c2023uz = this.a;
            c2023uz.b = null;
            c2023uz.c = null;
        }
        if (c1895sz == null) {
            c2183xT.b(Boolean.FALSE);
            return;
        }
        synchronized (c0388Oz.A) {
            try {
                BinderC0362Nz binderC0362Nz = (BinderC0362Nz) c0388Oz.A.remove(c1895sz);
                if (binderC0362Nz == null) {
                    c2183xT.b(Boolean.FALSE);
                    return;
                }
                C2023uz a = binderC0362Nz.a.a();
                a.b = null;
                a.c = null;
                if (z) {
                    if (c0388Oz.v()) {
                        InterfaceC0460Rt interfaceC0460Rt = (InterfaceC0460Rt) c0388Oz.m();
                        LocationReceiver locationReceiver = new LocationReceiver(2, null, binderC0362Nz, null, "ILocationCallback@" + System.identityHashCode(binderC0362Nz));
                        BinderC0259Jz binderC0259Jz = new BinderC0259Jz(Boolean.TRUE, c2183xT);
                        C0408Pt c0408Pt = (C0408Pt) interfaceC0460Rt;
                        Parcel n = c0408Pt.n();
                        AbstractC0367Oe.b(n, locationReceiver);
                        AbstractC0367Oe.c(n, binderC0259Jz);
                        c0408Pt.w(n, 89);
                    } else {
                        InterfaceC0460Rt interfaceC0460Rt2 = (InterfaceC0460Rt) c0388Oz.m();
                        LocationRequestUpdateData locationRequestUpdateData = new LocationRequestUpdateData(2, null, null, binderC0362Nz, null, new BinderC0285Kz(c2183xT), null);
                        C0408Pt c0408Pt2 = (C0408Pt) interfaceC0460Rt2;
                        Parcel n2 = c0408Pt2.n();
                        AbstractC0367Oe.b(n2, locationRequestUpdateData);
                        c0408Pt2.w(n2, 59);
                    }
                } else {
                    c2183xT.b(Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
