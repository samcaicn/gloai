package WV;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.clearcut.internal.BatchedLogErrorParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xe, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C2194xe implements SK {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2194xe(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public Object a(ET et) {
        if (!et.j()) {
            Log.e("ClearcutLoggerApiImpl", "Error resolving compliance data.", et.h());
            return et;
        }
        return (ET) ((C2130we) this.a).apply((C1874se) this.b);
    }

    @Override // WV.SK
    public void accept(Object obj, Object obj2) {
        ((C0004Ae) this.a).getClass();
        BinderC2258ye binderC2258ye = new BinderC2258ye(0, (C2183xT) obj2);
        C1186ht c1186ht = (C1186ht) ((InterfaceC1378kt) ((C0030Be) obj).m());
        Parcel n = c1186ht.n();
        AbstractC0367Oe.c(n, binderC2258ye);
        AbstractC0367Oe.b(n, (BatchedLogErrorParcelable) this.b);
        c1186ht.J(n, 8);
    }
}
