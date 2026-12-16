package WV;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.play.core.integrity.StandardIntegrityException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class UQ extends WQ {
    public final /* synthetic */ int c;
    public final /* synthetic */ A5 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ C2183xT g;
    public final /* synthetic */ XQ h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UQ(XQ xq, C2183xT c2183xT, int i, A5 a5, long j, long j2, C2183xT c2183xT2) {
        super(xq, c2183xT);
        this.c = i;
        this.d = a5;
        this.e = j;
        this.f = j2;
        this.g = c2183xT2;
        this.h = xq;
    }

    @Override // WV.AbstractRunnableC2240yM
    public final void b() {
        A5 a5 = this.d;
        C2183xT c2183xT = this.g;
        XQ xq = this.h;
        if (XQ.d(xq)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        if (XQ.a(xq, this.c)) {
            a(new StandardIntegrityException(-14, null));
            return;
        }
        try {
            InterfaceC0201Ht interfaceC0201Ht = xq.e.n;
            Bundle b = XQ.b(xq, a5, this.e, this.f, this.c);
            VQ vq = new VQ(xq, c2183xT, 0);
            C0149Ft c0149Ft = (C0149Ft) interfaceC0201Ht;
            Parcel n = c0149Ft.n();
            AbstractC0367Oe.b(n, b);
            AbstractC0367Oe.c(n, vq);
            c0149Ft.J(n, 3);
        } catch (RemoteException e) {
            xq.a.a(e, "requestExpressIntegrityToken(%s, %s, %s)", a5.a, a5.b, Long.valueOf(this.e));
            c2183xT.c(new StandardIntegrityException(-100, e));
        }
    }
}
