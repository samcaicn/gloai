package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _GameExtraInfo_ProtoDecoder implements b<GameExtraInfo> {
    public static GameExtraInfo decodeStatic(g gVar) throws Exception {
        GameExtraInfo gameExtraInfo = new GameExtraInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return gameExtraInfo;
            }
            if (b == 1) {
                gameExtraInfo.kind = h.b(gVar);
            } else if (b == 2) {
                gameExtraInfo.status = h.b(gVar);
            } else if (b == 3) {
                gameExtraInfo.gameId = h.c(gVar);
            } else if (b == 4) {
                gameExtraInfo.gameKind = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final GameExtraInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
