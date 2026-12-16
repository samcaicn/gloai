package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _AnchorABMap_ProtoDecoder implements b<AnchorABMap> {
    public static AnchorABMap decodeStatic(g gVar) throws Exception {
        AnchorABMap anchorABMap = new AnchorABMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return anchorABMap;
            }
            if (b == 1) {
                anchorABMap.bigPartyEnableOpenCamera = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final AnchorABMap decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
