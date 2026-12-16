package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleStarActivityGradeChange_ProtoDecoder implements b<BattleStarActivityGradeChange> {
    public static BattleStarActivityGradeChange decodeStatic(g gVar) throws Exception {
        BattleStarActivityGradeChange battleStarActivityGradeChange = new BattleStarActivityGradeChange();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleStarActivityGradeChange;
            }
            if (b == 1) {
                battleStarActivityGradeChange.star = h.c(gVar);
            } else if (b == 2) {
                battleStarActivityGradeChange.score = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleStarActivityGradeChange decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
