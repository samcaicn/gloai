package WV;

import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.we, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C2130we implements InterfaceC0379Oq {
    public final /* synthetic */ C0004Ae a;

    public /* synthetic */ C2130we(C0004Ae c0004Ae) {
        this.a = c0004Ae;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [WV.DH, java.lang.Object] */
    @Override // WV.InterfaceC0379Oq
    public final Object apply(Object obj) {
        boolean z;
        C0004Ae c0004Ae = this.a;
        c0004Ae.getClass();
        C2322ze c2322ze = new C2322ze(c0004Ae, (C1874se) obj, c0004Ae.i, C2031v5.c);
        if (!c2322ze.g && !((Boolean) BasePendingResult.h.get()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        c2322ze.g = z;
        C1055fs c1055fs = c0004Ae.k;
        c1055fs.getClass();
        F2 f2 = new F2(c2322ze);
        HandlerC0710aW handlerC0710aW = c1055fs.m;
        handlerC0710aW.sendMessage(handlerC0710aW.obtainMessage(4, new PJ(f2, c1055fs.i.get(), c0004Ae)));
        ?? obj2 = new Object();
        C2183xT c2183xT = new C2183xT();
        c2322ze.a(new CH(c2322ze, c2183xT, obj2));
        return c2183xT.a;
    }
}
