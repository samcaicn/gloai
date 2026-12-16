package WV;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.play.core.integrity.StandardIntegrityException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TQ extends WQ {
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ C2183xT e;
    public final /* synthetic */ XQ f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TQ(XQ xq, C2183xT c2183xT, int i, long j, C2183xT c2183xT2) {
        super(xq, c2183xT);
        this.c = i;
        this.d = j;
        this.e = c2183xT2;
        this.f = xq;
    }

    @Override // WV.AbstractRunnableC2240yM
    public final void b() {
        C2183xT c2183xT = this.e;
        long j = this.d;
        XQ xq = this.f;
        if (XQ.d(xq)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        int i = this.c;
        if (XQ.a(xq, i)) {
            a(new StandardIntegrityException(-14, null));
            return;
        }
        try {
            InterfaceC0201Ht interfaceC0201Ht = xq.e.n;
            Bundle c = XQ.c(xq, j, i);
            VQ vq = new VQ(xq, c2183xT, 1);
            C0149Ft c0149Ft = (C0149Ft) interfaceC0201Ht;
            Parcel n = c0149Ft.n();
            AbstractC0367Oe.b(n, c);
            AbstractC0367Oe.c(n, vq);
            c0149Ft.J(n, 2);
        } catch (RemoteException e) {
            xq.a.a(e, "warmUpIntegrityToken(%s)", Long.valueOf(j));
            c2183xT.c(new StandardIntegrityException(-100, e));
        }
    }
}
