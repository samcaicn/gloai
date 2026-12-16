package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleRivalTag_ProtoDecoder implements b<BattleRivalTag> {
    public static BattleRivalTag decodeStatic(g gVar) throws Exception {
        BattleRivalTag battleRivalTag = new BattleRivalTag();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleRivalTag;
            }
            if (b == 1) {
                battleRivalTag.backgroundImage = m.a(gVar);
            } else if (b == 2) {
                battleRivalTag.iconImage = m.a(gVar);
            } else if (b == 3) {
                battleRivalTag.content = h.d(gVar);
            } else if (b == 4) {
                battleRivalTag.fontColor = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleRivalTag decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
