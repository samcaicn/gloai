package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleConsecutiveRecordInfo_ProtoDecoder implements b<BattleConsecutiveRecordInfo> {
    public static BattleConsecutiveRecordInfo decodeStatic(g gVar) throws Exception {
        BattleConsecutiveRecordInfo battleConsecutiveRecordInfo = new BattleConsecutiveRecordInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleConsecutiveRecordInfo;
            }
            if (b == 1) {
                battleConsecutiveRecordInfo.battleResultType = h.b(gVar);
            } else if (b == 2) {
                battleConsecutiveRecordInfo.consecutiveCount = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleConsecutiveRecordInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
