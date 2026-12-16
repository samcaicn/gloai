package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleStarActivityGrade_ProtoDecoder implements b<BattleStarActivityGrade> {
    public static BattleStarActivityGrade decodeStatic(g gVar) throws Exception {
        BattleStarActivityGrade battleStarActivityGrade = new BattleStarActivityGrade();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleStarActivityGrade;
            }
            if (b == 1) {
                battleStarActivityGrade.grade = h.d(gVar);
            } else if (b == 2) {
                battleStarActivityGrade.level = h.c(gVar);
            } else if (b == 3) {
                battleStarActivityGrade.starCount = h.c(gVar);
            } else if (b == 4) {
                battleStarActivityGrade.targetStarCount = h.c(gVar);
            } else if (b == 5) {
                battleStarActivityGrade.gradeMedal = _BattleStarActivityGradeMedal_ProtoDecoder.decodeStatic(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleStarActivityGrade decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
