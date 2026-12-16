package WV;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0636Yn {
    public EnumC2157x3 a;
    public Context b;
    public A3 c;
    public final AbstractC0125Ev d;
    public LK e;
    public final HashMap f;
    public C0610Xn g;

    public C0636Yn() {
        this.a = EnumC2157x3.b;
        C0047Bv c0047Bv = AbstractC0125Ev.b;
        this.e = LK.e;
        this.f = new HashMap();
        this.d = null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [WV.A3, java.lang.Object] */
    public final C0662Zn a() {
        if (this.c == null) {
            Log.w("AppDoctorFixerContext", "No AppDoctorLogger set.");
            this.c = new Object();
        }
        return new C0662Zn(this);
    }

    public final void b(AbstractC0480Sn abstractC0480Sn, int i) {
        int i2;
        abstractC0480Sn.getClass();
        EnumC0454Rn enumC0454Rn = EnumC0454Rn.h;
        HashMap hashMap = this.f;
        if (hashMap.containsKey(enumC0454Rn)) {
            int c = AbstractC2244yQ.c(i);
            if (c != 0) {
                i2 = 4;
                if (c != 2) {
                    if (c != 4) {
                        if (c != 5) {
                            i2 = 2;
                        } else {
                            i2 = 6;
                        }
                    } else {
                        i2 = 5;
                    }
                }
            } else {
                i2 = 1;
            }
            hashMap.put(enumC0454Rn, new C0506Tn(enumC0454Rn, i2));
            return;
        }
        throw new IllegalArgumentException("Status of 'AppDoctorSafeMode' cannot be updated since no original status was set.");
    }

    public C0636Yn(C0662Zn c0662Zn) {
        this.a = EnumC2157x3.b;
        C0047Bv c0047Bv = AbstractC0125Ev.b;
        this.e = LK.e;
        this.f = new HashMap();
        this.a = c0662Zn.a;
        this.b = c0662Zn.b;
        this.c = c0662Zn.c;
        this.d = c0662Zn.d;
        this.e = c0662Zn.e;
        AbstractC0125Ev abstractC0125Ev = (AbstractC0125Ev) c0662Zn.f.values();
        for (int i = 0; i < abstractC0125Ev.size(); i++) {
            C0506Tn c0506Tn = (C0506Tn) abstractC0125Ev.get(i);
            this.f.put(c0506Tn.a, c0506Tn);
        }
        this.g = c0662Zn.g;
    }
}
