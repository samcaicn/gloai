package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattlePrecisionMatcher_ProtoDecoder implements b<BattlePrecisionMatcher> {
    public static BattlePrecisionMatcher decodeStatic(g gVar) throws Exception {
        BattlePrecisionMatcher battlePrecisionMatcher = new BattlePrecisionMatcher();
        battlePrecisionMatcher.tagList = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battlePrecisionMatcher;
            }
            if (b == 1) {
                battlePrecisionMatcher.userId = h.d(gVar);
            } else if (b == 3) {
                battlePrecisionMatcher.room = _Room_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 4) {
                battlePrecisionMatcher.status = h.b(gVar);
            } else if (b == 5) {
                battlePrecisionMatcher.tagList.add(_BattleRivalTag_ProtoDecoder.decodeStatic(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattlePrecisionMatcher decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
