package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _CityEffect_ProtoDecoder implements b<CityEffect> {
    public static CityEffect decodeStatic(g gVar) throws Exception {
        CityEffect cityEffect = new CityEffect();
        cityEffect.showEffectUserIdList = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return cityEffect;
            }
            if (b == 1) {
                cityEffect.cityEffect = m.a(gVar);
            } else if (b == 2) {
                cityEffect.city = h.d(gVar);
            } else if (b == 3) {
                cityEffect.showEffectUserIdList.add(String.valueOf(h.c(gVar)));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final CityEffect decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
