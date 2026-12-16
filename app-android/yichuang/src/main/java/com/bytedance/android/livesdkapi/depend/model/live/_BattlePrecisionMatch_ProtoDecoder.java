package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattlePrecisionMatch_ProtoDecoder implements b<BattlePrecisionMatch> {
    public static BattlePrecisionMatch decodeStatic(g gVar) throws Exception {
        BattlePrecisionMatch battlePrecisionMatch = new BattlePrecisionMatch();
        battlePrecisionMatch.matcherList = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battlePrecisionMatch;
            }
            if (b == 1) {
                battlePrecisionMatch.sponsorId = h.d(gVar);
            } else if (b == 3) {
                battlePrecisionMatch.matcherList.add(_BattlePrecisionMatcher_ProtoDecoder.decodeStatic(gVar));
            } else if (b == 4) {
                battlePrecisionMatch.matchReason = h.d(gVar);
            } else if (b == 5) {
                battlePrecisionMatch.waitSeconds = h.c(gVar);
            } else if (b == 6) {
                battlePrecisionMatch.precisionMatchId = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattlePrecisionMatch decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
