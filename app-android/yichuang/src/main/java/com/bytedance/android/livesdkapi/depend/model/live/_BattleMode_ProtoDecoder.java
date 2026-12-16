package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleMode_ProtoDecoder implements b<BattleMode> {
    public static BattleMode decodeStatic(g gVar) throws Exception {
        BattleMode battleMode = new BattleMode();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleMode;
            }
            if (b == 1) {
                battleMode.mode = h.b(gVar);
            } else if (b == 2) {
                battleMode.stealTowerData = _BattleMode_StealTowerData_ProtoDecoder.decodeStatic(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleMode decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
