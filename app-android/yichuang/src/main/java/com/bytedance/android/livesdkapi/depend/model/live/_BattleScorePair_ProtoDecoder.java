package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleScorePair_ProtoDecoder implements b<BattleScorePair> {
    public static BattleScorePair decodeStatic(g gVar) throws Exception {
        BattleScorePair battleScorePair = new BattleScorePair();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        battleScorePair.score = (int) h.c(gVar);
                        break;
                    case 2:
                        battleScorePair.userId = h.d(gVar);
                        break;
                    case 3:
                    default:
                        h.f(gVar);
                        break;
                    case 4:
                        battleScorePair.scoreRelativeText = h.d(gVar);
                        break;
                    case 5:
                        battleScorePair.isHugeRewardPk = h.a(gVar);
                        break;
                    case 6:
                        battleScorePair.roomLikeTrigger = h.a(gVar);
                        break;
                    case 7:
                        battleScorePair.scoreText = h.d(gVar);
                        break;
                    case 8:
                        battleScorePair.battleRank = (int) h.c(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return battleScorePair;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleScorePair decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
