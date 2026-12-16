package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LiveHashTagInfo_ProtoDecoder implements b<LiveHashTagInfo> {
    public static LiveHashTagInfo decodeStatic(g gVar) throws Exception {
        LiveHashTagInfo liveHashTagInfo = new LiveHashTagInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return liveHashTagInfo;
            }
            if (b == 1) {
                liveHashTagInfo.id = h.d(gVar);
            } else if (b == 2) {
                liveHashTagInfo.name = h.d(gVar);
            } else if (b == 3) {
                liveHashTagInfo.desc = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LiveHashTagInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
