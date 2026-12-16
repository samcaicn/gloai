package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleStarActivityGradeMedal_ProtoDecoder implements b<BattleStarActivityGradeMedal> {
    public static BattleStarActivityGradeMedal decodeStatic(g gVar) throws Exception {
        BattleStarActivityGradeMedal battleStarActivityGradeMedal = new BattleStarActivityGradeMedal();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleStarActivityGradeMedal;
            }
            if (b == 1) {
                battleStarActivityGradeMedal.gradeMedal = m.a(gVar);
            } else if (b == 2) {
                battleStarActivityGradeMedal.levelImage = m.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleStarActivityGradeMedal decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
