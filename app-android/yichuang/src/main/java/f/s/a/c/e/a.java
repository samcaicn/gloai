package f.s.a.c.e;

import com.meicam.effect.sdk.NvsVideoEffect;
import com.meicam.sdk.NvsMakeupEffectInfo;
import com.meishe.nveffectkit.makeup.NveComposeMakeup;
import com.meishe.nveffectkit.makeup.NveMakeupTypeEnum;
import f.s.a.l.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: MakeUpController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public boolean a;
    public HashMap<NveMakeupTypeEnum, f.s.a.f.b> b;
    public List<NvsVideoEffect> c;
    public List<NvsVideoEffect> d;

    /* compiled from: MakeUpController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a();
    }

    public static a d() {
        return b.a;
    }

    public void a(NveMakeupTypeEnum nveMakeupTypeEnum, f.s.a.f.b bVar) {
        if (bVar == null) {
            d.c("MakeUpController", "addSingleMakeUp: singleMakeUp is null!");
            return;
        }
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            d.c("MakeUpController", "addSingleMakeUp: videoEffect is null!");
            return;
        }
        this.b.put(nveMakeupTypeEnum, bVar);
        if (!bVar.e()) {
            bVar.g(1.0f);
        }
        j(nveMakeupTypeEnum, d, bVar);
    }

    public void b(f.s.a.f.a aVar) {
        if (aVar != null && aVar.b()) {
            NvsVideoEffect d = f.s.a.c.b.a.e().d();
            d.setIntVal("Makeup Custom Enabled Flag", NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL);
            m(aVar, d);
            l(aVar.g(), d, false);
            f.s.a.c.a.a().d(d, aVar.a());
            return;
        }
        NvsVideoEffect d2 = f.s.a.c.b.a.e().d();
        Iterator<Map.Entry<NveMakeupTypeEnum, f.s.a.f.b>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            i(it.next().getKey());
        }
        if (aVar != null) {
            l(aVar.g(), d2, true);
        } else {
            this.a = false;
        }
    }

    public List<NvsVideoEffect> c() {
        return this.d;
    }

    public List<NvsVideoEffect> e() {
        return this.c;
    }

    public boolean f() {
        return this.a || !this.b.isEmpty();
    }

    public void g() {
        this.d.clear();
    }

    public void h() {
        this.c.clear();
    }

    public void i(NveMakeupTypeEnum nveMakeupTypeEnum) {
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            d.c("MakeUpController", "removeSingleMakeUp: videoEffect is null!");
            return;
        }
        this.b.remove(nveMakeupTypeEnum);
        d.setColorVal("Makeup " + nveMakeupTypeEnum + " Color", null);
        d.setFloatVal("Makeup " + nveMakeupTypeEnum + " Intensity", 0.0d);
        d.setStringVal("Makeup " + nveMakeupTypeEnum + " Package Id", "");
    }

    public final void j(NveMakeupTypeEnum nveMakeupTypeEnum, NvsVideoEffect nvsVideoEffect, f.s.a.f.b bVar) {
        nvsVideoEffect.setStringVal("Makeup " + nveMakeupTypeEnum + " Package Id", bVar.c());
        nvsVideoEffect.getColorVal("Makeup " + nveMakeupTypeEnum + " Color");
        if (bVar.d()) {
            nvsVideoEffect.setColorVal("Makeup " + nveMakeupTypeEnum + " Color", bVar.a());
        } else {
            bVar.f(nvsVideoEffect.getColorVal("Makeup " + nveMakeupTypeEnum + " Color"));
        }
        if (bVar.e()) {
            nvsVideoEffect.setFloatVal("Makeup " + nveMakeupTypeEnum + " Intensity", bVar.b());
            return;
        }
        bVar.g((float) nvsVideoEffect.getFloatVal("Makeup " + nveMakeupTypeEnum + " Intensity"));
    }

    public void k(NveMakeupTypeEnum nveMakeupTypeEnum, f.s.a.f.b bVar) {
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            d.c("MakeUpController", "setShapeDegree: Need useShapeData first!");
            return;
        }
        d.setFloatVal("Makeup " + nveMakeupTypeEnum + " Intensity", bVar.b());
    }

    public final void l(NveComposeMakeup nveComposeMakeup, NvsVideoEffect nvsVideoEffect, boolean z) {
        if (nvsVideoEffect == null) {
            d.c("MakeUpController", "useComposeMakeup: videoEffect is null!");
            return;
        }
        if (nveComposeMakeup == null) {
            d.c("MakeUpController", "useComposeMakeup: composeMakeup is null!");
            return;
        }
        this.a = !z;
        f.s.a.d.a effectContent = nveComposeMakeup.getEffectContent();
        if (effectContent == null) {
            return;
        }
        nveComposeMakeup.getIntensity();
        effectContent.a();
        throw null;
    }

    public final void m(f.s.a.f.a aVar, NvsVideoEffect nvsVideoEffect) {
        if (nvsVideoEffect == null) {
            d.c("MakeUpController", "useSingleMakeData: videoEffect is null!");
            return;
        }
        HashMap<NveMakeupTypeEnum, f.s.a.f.b> h = aVar.h();
        if (h == null) {
            d.c("MakeUpController", "useSingleMakeData: hashMap is NULL!");
            return;
        }
        for (Map.Entry<NveMakeupTypeEnum, f.s.a.f.b> entry : h.entrySet()) {
            NveMakeupTypeEnum key = entry.getKey();
            f.s.a.f.b value = entry.getValue();
            j(key, nvsVideoEffect, value);
            this.b.put(key, value);
        }
    }

    public a() {
        this.a = false;
        this.b = new HashMap<>();
        this.c = new ArrayList();
        this.d = new ArrayList();
    }
}
