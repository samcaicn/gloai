package glide.s_.a.f;

import com.meishe.nveffectkit.makeup.NveComposeMakeup;
import com.meishe.nveffectkit.makeup.NveMakeupTypeEnum;
import glide.s_.a.l.d;
import java.util.HashMap;

/* compiled from: NveMakeup.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a extends glide.s_.a.d.b {

    /* renamed from: c, reason: collision with root package name */
    public HashMap<NveMakeupTypeEnum, b> f81101c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    public NveComposeMakeup f81102d;

    public void f(NveMakeupTypeEnum nveMakeupTypeEnum, b bVar) {
        if (bVar == null) {
            d.c("NvMakeup", "addSingleMakeUp: nvSingleMakeUp is NULL!");
        } else {
            this.f81101c.put(nveMakeupTypeEnum, bVar);
            glide.s_.a.c.e.a.d().a(nveMakeupTypeEnum, bVar);
        }
    }

    public NveComposeMakeup g() {
        return this.f81102d;
    }

    public HashMap<NveMakeupTypeEnum, b> h() {
        return this.f81101c;
    }

    public void i(NveMakeupTypeEnum nveMakeupTypeEnum) {
        if (this.f81101c.containsKey(nveMakeupTypeEnum)) {
            glide.s_.a.c.e.a.d().i(nveMakeupTypeEnum);
            this.f81101c.remove(nveMakeupTypeEnum);
        }
    }

    public void j(NveMakeupTypeEnum nveMakeupTypeEnum, float f2) {
        if (this.f81101c.isEmpty() || !this.f81101c.containsKey(nveMakeupTypeEnum)) {
            return;
        }
        b bVar = this.f81101c.get(nveMakeupTypeEnum);
        bVar.g(f2);
        glide.s_.a.c.e.a.d().k(nveMakeupTypeEnum, bVar);
    }
}
