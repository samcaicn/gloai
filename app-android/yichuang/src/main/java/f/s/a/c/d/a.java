package f.s.a.c.d;

import android.text.TextUtils;
import com.meicam.effect.sdk.NvsEffectSdkContext;
import com.meicam.effect.sdk.NvsVideoEffect;
import com.meicam.sdk.NvsRational;
import f.s.a.l.d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FilterController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public List<NvsVideoEffect> a;
    public List<NvsVideoEffect> b;

    /* compiled from: FilterController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a();
    }

    public static a g() {
        return b.a;
    }

    public void a(f.s.a.e.a aVar) {
        if (aVar != null && aVar.g() != null && !aVar.g().isEmpty()) {
            b(aVar);
        } else {
            d.c("FilterController", "applyFilter: filter data is error!");
        }
    }

    public final void b(f.s.a.e.a aVar) {
        for (NvsVideoEffect nvsVideoEffect : this.a) {
            if (nvsVideoEffect.getVideoFxPackageId().equals(aVar.g()) || nvsVideoEffect.getBuiltinVideoFxName().equals(aVar.g())) {
                aVar.h(aVar.f());
                return;
            }
        }
        NvsRational nvsRational = new NvsRational(9, 16);
        if (TextUtils.isEmpty(aVar.g())) {
            return;
        }
        NvsVideoEffect createVideoEffect = NvsEffectSdkContext.getInstance().createVideoEffect(aVar.g(), nvsRational);
        if (createVideoEffect != null) {
            this.a.add(createVideoEffect);
            createVideoEffect.setFilterIntensity(aVar.f());
            f.s.a.c.a.a().d(createVideoEffect, aVar.a());
            return;
        }
        d.c("FilterController", "createFilterEffect: videoEffect is NULL!");
    }

    public void c() {
        this.b.clear();
        this.a.clear();
    }

    public List<NvsVideoEffect> d() {
        return this.b;
    }

    public List<NvsVideoEffect> e() {
        return this.a;
    }

    public float f(String str) {
        for (NvsVideoEffect nvsVideoEffect : this.a) {
            if (str.equals(nvsVideoEffect.getVideoFxPackageId()) || str.equals(nvsVideoEffect.getBuiltinVideoFxName())) {
                return nvsVideoEffect.getFilterIntensity();
            }
        }
        d.c("FilterController", "setFilterIntensity: mFilterEffect is null!");
        return 0.0f;
    }

    public void h() {
        this.b.clear();
    }

    public void i(String str) {
        for (NvsVideoEffect nvsVideoEffect : this.a) {
            if (str.equals(nvsVideoEffect.getVideoFxPackageId()) || str.equals(nvsVideoEffect.getBuiltinVideoFxName())) {
                this.b.add(nvsVideoEffect);
                this.a.remove(nvsVideoEffect);
                return;
            }
        }
    }

    public void j(float f2, String str) {
        for (NvsVideoEffect nvsVideoEffect : this.a) {
            if (str.equals(nvsVideoEffect.getVideoFxPackageId()) || str.equals(nvsVideoEffect.getBuiltinVideoFxName())) {
                nvsVideoEffect.setFilterIntensity(f2);
                return;
            }
        }
    }

    public a() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }
}
