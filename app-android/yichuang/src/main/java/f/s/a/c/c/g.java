package f.s.a.c.c;

import com.meicam.effect.sdk.NvsEffectSdkContext;
import com.meicam.effect.sdk.NvsVideoEffect;
import com.meicam.sdk.NvsRational;

/* compiled from: SharpnessController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class g {
    public static final String b = "g";
    public NvsVideoEffect a;

    /* compiled from: SharpnessController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final g a = new g();
    }

    public static g d() {
        return b.a;
    }

    public void a(f.s.a.b.a aVar) {
        if (aVar == null) {
            f.s.a.l.d.c(b, "applyDefinition: data is null, please check!");
            return;
        }
        if (this.a == null) {
            f();
        }
        NvsVideoEffect nvsVideoEffect = this.a;
        if (nvsVideoEffect == null) {
            f.s.a.l.d.c(b, "applySharpness: mSharpnessEffect is null, please check lic!");
        } else {
            nvsVideoEffect.setFloatVal("Amount", aVar.i());
        }
    }

    public void b() {
        NvsVideoEffect nvsVideoEffect = this.a;
        if (nvsVideoEffect == null) {
            return;
        }
        nvsVideoEffect.setFloatVal("Amount", 0.0d);
    }

    public void c() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public NvsVideoEffect e() {
        return this.a;
    }

    public final void f() {
        if (this.a == null) {
            this.a = NvsEffectSdkContext.getInstance().createVideoEffect("Sharpen", new NvsRational(9, 16));
        }
    }

    public g() {
    }
}
