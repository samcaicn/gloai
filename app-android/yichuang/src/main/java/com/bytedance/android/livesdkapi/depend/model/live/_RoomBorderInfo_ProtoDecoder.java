package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _RoomBorderInfo_ProtoDecoder implements b<RoomBorderInfo> {
    public static RoomBorderInfo decodeStatic(g gVar) throws Exception {
        RoomBorderInfo roomBorderInfo = new RoomBorderInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return roomBorderInfo;
            }
            if (b == 1) {
                roomBorderInfo.borderType = h.c(gVar);
            } else if (b == 2) {
                roomBorderInfo.staticBorderInfo = _RoomBorderInfo_StaticBorderInfo_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 3) {
                roomBorderInfo.dynamicBorderInfo = _RoomBorderInfo_DynamicBorderInfo_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 4) {
                roomBorderInfo.duration = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final RoomBorderInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
