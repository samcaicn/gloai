package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleMultipleMatchesUserInfo_ProtoDecoder implements b<BattleMultipleMatchesUserInfo> {
    public static BattleMultipleMatchesUserInfo decodeStatic(g gVar) throws Exception {
        BattleMultipleMatchesUserInfo battleMultipleMatchesUserInfo = new BattleMultipleMatchesUserInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleMultipleMatchesUserInfo;
            }
            if (b == 1) {
                battleMultipleMatchesUserInfo.winCount = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleMultipleMatchesUserInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
