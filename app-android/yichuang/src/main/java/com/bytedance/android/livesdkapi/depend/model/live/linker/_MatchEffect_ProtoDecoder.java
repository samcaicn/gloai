package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _MatchEffect_ProtoDecoder implements b<MatchEffect> {
    public static MatchEffect decodeStatic(g gVar) throws Exception {
        MatchEffect matchEffect = new MatchEffect();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return matchEffect;
            }
            if (b == 1) {
                matchEffect.showEffect = h.a(gVar);
            } else if (b == 2) {
                matchEffect.matchEffect = m.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final MatchEffect decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
