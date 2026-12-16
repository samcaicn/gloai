package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleArmy;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleArmy_RankUser_ProtoDecoder implements b<BattleArmy.RankUser> {
    public static BattleArmy.RankUser decodeStatic(g gVar) throws Exception {
        BattleArmy.RankUser rankUser = new BattleArmy.RankUser();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return rankUser;
            }
            if (b == 1) {
                rankUser.userId = h.d(gVar);
            } else if (b == 3) {
                rankUser.nickname = h.d(gVar);
            } else if (b == 4) {
                rankUser.avatar = m.a(gVar);
            } else if (b == 5) {
                rankUser.score = (int) h.c(gVar);
            } else if (b == 6) {
                rankUser.uidStr = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleArmy.RankUser decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
