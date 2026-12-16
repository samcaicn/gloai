package WV;

import android.content.Context;
import android.os.Looper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1115gn extends AbstractC2156x2 {
    public final String a;
    public final String b;
    public final int c;

    public C1115gn(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    @Override // WV.AbstractC2156x2
    public final A2 a(Context context, Looper looper, C0264Ke c0264Ke, Object obj, InterfaceC0536Ur interfaceC0536Ur, InterfaceC0562Vr interfaceC0562Vr) {
        return new C1180hn(this.a, this.b, this.c, context, looper, c0264Ke, interfaceC0536Ur, interfaceC0562Vr);
    }
}
