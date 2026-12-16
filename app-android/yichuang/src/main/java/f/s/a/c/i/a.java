package f.s.a.c.i;

import com.meicam.effect.sdk.NvsEffectSdkContext;
import com.meicam.effect.sdk.NvsVideoEffect;
import com.meicam.sdk.NvsRational;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TransController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public NvsVideoEffect a;
    public List<NvsVideoEffect> b;

    /* compiled from: TransController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a();
    }

    public static a b() {
        return b.a;
    }

    public void a() {
        if (this.a != null) {
            this.a = null;
        }
        List<NvsVideoEffect> list = this.b;
        if (list != null) {
            list.clear();
            this.b = null;
        }
    }

    public NvsVideoEffect c() {
        if (this.a == null) {
            NvsVideoEffect createVideoEffect = NvsEffectSdkContext.getInstance().createVideoEffect("Transform 2D", new NvsRational(9, 16));
            this.a = createVideoEffect;
            createVideoEffect.setFloatVal("Rotation", 180.0d);
            this.a.setFloatVal("Scale X", -1.0d);
        }
        return this.a;
    }

    public List<NvsVideoEffect> d() {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.clear();
        this.b.add(this.a);
        return this.b;
    }

    public a() {
    }
}
