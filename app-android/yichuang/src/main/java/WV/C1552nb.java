package WV;

import android.os.BatteryManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1552nb extends AbstractC1455m4 {
    public final /* synthetic */ C1360kb g;
    public final /* synthetic */ C1680pb h;

    public C1552nb(C1680pb c1680pb, C1360kb c1360kb) {
        this.g = c1360kb;
        this.h = c1680pb;
    }

    @Override // WV.AbstractC1455m4
    public final Object b() {
        double intProperty = r0.a.getIntProperty(4) / 100.0d;
        BatteryManager batteryManager = this.h.d.a;
        double intProperty2 = batteryManager.getIntProperty(1);
        double intProperty3 = batteryManager.getIntProperty(3);
        C1360kb c1360kb = this.g;
        if (c1360kb.b) {
            if (c1360kb.c == Double.POSITIVE_INFINITY && intProperty3 > 0.0d) {
                c1360kb.c = Math.ceil((1.0d - intProperty) * (intProperty2 / intProperty3) * 3600.0d);
                return c1360kb;
            }
        } else if (intProperty3 < 0.0d) {
            c1360kb.d = Math.floor((intProperty2 / (-intProperty3)) * intProperty * 3600.0d);
        }
        return c1360kb;
    }

    @Override // WV.AbstractC1455m4
    public final void g(Object obj) {
        this.h.a.a((C1360kb) obj);
    }
}
