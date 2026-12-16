package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _RoomBorderInfo_StaticBorderInfo_ProtoDecoder implements b<RoomBorderInfo.StaticBorderInfo> {
    public static RoomBorderInfo.StaticBorderInfo decodeStatic(g gVar) throws Exception {
        RoomBorderInfo.StaticBorderInfo staticBorderInfo = new RoomBorderInfo.StaticBorderInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return staticBorderInfo;
            }
            if (b == 1) {
                staticBorderInfo.top = m.a(gVar);
            } else if (b == 2) {
                staticBorderInfo.bottom = m.a(gVar);
            } else if (b == 3) {
                staticBorderInfo.left = m.a(gVar);
            } else if (b == 4) {
                staticBorderInfo.right = m.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final RoomBorderInfo.StaticBorderInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
