package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleOperationalPlay_ProtoDecoder implements b<BattleOperationalPlay> {
    public static BattleOperationalPlay decodeStatic(g gVar) throws Exception {
        BattleOperationalPlay battleOperationalPlay = new BattleOperationalPlay();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleOperationalPlay;
            }
            if (b == 1) {
                battleOperationalPlay.operationalPlayType = h.b(gVar);
            } else if (b == 2) {
                battleOperationalPlay.multipleMatches3 = _BattleMultipleMatches3_ProtoDecoder.decodeStatic(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleOperationalPlay decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
