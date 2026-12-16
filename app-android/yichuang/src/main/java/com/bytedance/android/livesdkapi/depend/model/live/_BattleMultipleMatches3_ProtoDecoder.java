package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleMultipleMatches3_ProtoDecoder implements b<BattleMultipleMatches3> {
    public static BattleMultipleMatches3 decodeStatic(g gVar) throws Exception {
        BattleMultipleMatches3 battleMultipleMatches3 = new BattleMultipleMatches3();
        battleMultipleMatches3.userInfoMap = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleMultipleMatches3;
            }
            if (b == 1) {
                long a2 = gVar.a();
                String str = null;
                BattleMultipleMatchesUserInfo battleMultipleMatchesUserInfo = null;
                while (true) {
                    int b2 = gVar.b();
                    if (b2 == -1) {
                        break;
                    }
                    if (b2 == 1) {
                        str = h.d(gVar);
                    } else if (b2 == 2) {
                        battleMultipleMatchesUserInfo = _BattleMultipleMatchesUserInfo_ProtoDecoder.decodeStatic(gVar);
                    }
                }
                gVar.a(a2);
                if (str == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (battleMultipleMatchesUserInfo == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                battleMultipleMatches3.userInfoMap.put(str, battleMultipleMatchesUserInfo);
            } else if (b == 2) {
                battleMultipleMatches3.currentMatch = h.c(gVar);
            } else if (b == 3) {
                battleMultipleMatches3.end = h.a(gVar);
            } else if (b == 4) {
                battleMultipleMatches3.winnerUid = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleMultipleMatches3 decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
