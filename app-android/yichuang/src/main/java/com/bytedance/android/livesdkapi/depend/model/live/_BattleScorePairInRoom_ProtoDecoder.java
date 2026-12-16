package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleScorePairInRoom_ProtoDecoder implements b<BattleScorePairInRoom> {
    public static BattleScorePairInRoom decodeStatic(g gVar) throws Exception {
        BattleScorePairInRoom battleScorePairInRoom = new BattleScorePairInRoom();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleScorePairInRoom;
            }
            if (b == 1) {
                battleScorePairInRoom.userId = h.d(gVar);
            } else if (b == 2) {
                battleScorePairInRoom.score = (int) h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleScorePairInRoom decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
