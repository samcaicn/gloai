package f.s.a.c.c;

import com.meicam.effect.sdk.NvsEffectSdkContext;
import com.meicam.effect.sdk.NvsVideoEffect;
import com.meicam.sdk.NvsRational;

/* compiled from: DefinitionController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    public static final String b = "d";
    public NvsVideoEffect a;

    /* compiled from: DefinitionController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final d a = new d();
    }

    public static d e() {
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
            f.s.a.l.d.c(b, "applyDefinition: mDefinitionEffect is null, please check lic!");
        } else {
            nvsVideoEffect.setFloatVal("Intensity", aVar.h());
        }
    }

    public void b() {
        NvsVideoEffect nvsVideoEffect = this.a;
        if (nvsVideoEffect == null) {
            return;
        }
        nvsVideoEffect.setFloatVal("Intensity", 0.0d);
    }

    public void c() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public NvsVideoEffect d() {
        return this.a;
    }

    public final void f() {
        if (this.a == null) {
            this.a = NvsEffectSdkContext.getInstance().createVideoEffect("Definition", new NvsRational(9, 16));
        }
    }

    public d() {
    }
}
