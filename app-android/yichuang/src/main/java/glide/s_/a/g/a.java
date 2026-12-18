package glide.s_.a.g;

import com.meishe.nveffectkit.microShape.NveMicroShapeTypeEnum;
import java.util.HashMap;

/* compiled from: NveMicroShape.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a extends glide.s_.a.d.b {

    /* renamed from: c, reason: collision with root package name */
    public HashMap<NveMicroShapeTypeEnum, b> f81108c = new HashMap<>();

    public HashMap<NveMicroShapeTypeEnum, b> f() {
        return this.f81108c;
    }

    public void g(NveMicroShapeTypeEnum nveMicroShapeTypeEnum, float f2) {
        if (this.f81108c.isEmpty() || !this.f81108c.containsKey(nveMicroShapeTypeEnum)) {
            return;
        }
        b bVar = this.f81108c.get(nveMicroShapeTypeEnum);
        bVar.c(f2);
        glide.s_.a.c.f.a_.c().e(nveMicroShapeTypeEnum, bVar);
    }

    public void h(NveMicroShapeTypeEnum nveMicroShapeTypeEnum, b bVar) {
        if (bVar == null) {
            return;
        }
        this.f81108c.put(nveMicroShapeTypeEnum, bVar);
        glide.s_.a.c.f.a_.c().f(nveMicroShapeTypeEnum, bVar);
        glide.s_.a.c.f.a_.c().e(nveMicroShapeTypeEnum, bVar);
    }
}
