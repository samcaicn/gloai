package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleArmy_ProtoDecoder implements b<BattleArmy> {
    public static BattleArmy decodeStatic(g gVar) throws Exception {
        BattleArmy battleArmy = new BattleArmy();
        battleArmy.rankList = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleArmy;
            }
            if (b == 1) {
                battleArmy.anchorId = h.d(gVar);
            } else if (b == 3) {
                battleArmy.rankList.add(_BattleArmy_RankUser_ProtoDecoder.decodeStatic(gVar));
            } else if (b == 4) {
                battleArmy.anchorIdStr = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleArmy decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
