package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleTitleConfig_ProtoDecoder implements b<BattleTitleConfig> {
    public static BattleTitleConfig decodeStatic(g gVar) throws Exception {
        BattleTitleConfig battleTitleConfig = new BattleTitleConfig();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return battleTitleConfig;
            }
            if (b == 2) {
                battleTitleConfig.content = h.d(gVar);
            } else if (b == 3) {
                battleTitleConfig.scheme = h.d(gVar);
            } else if (b == 4) {
                battleTitleConfig.schemeHotsoon = h.d(gVar);
            } else if (b == 7) {
                battleTitleConfig.newIcon = m.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleTitleConfig decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
