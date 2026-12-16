package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LiveHotSpotInfo_ProtoDecoder implements b<LiveHotSpotInfo> {
    public static LiveHotSpotInfo decodeStatic(g gVar) throws Exception {
        LiveHotSpotInfo liveHotSpotInfo = new LiveHotSpotInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return liveHotSpotInfo;
            }
            if (b == 1) {
                liveHotSpotInfo.id = h.d(gVar);
            } else if (b == 2) {
                liveHotSpotInfo.title = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LiveHotSpotInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
