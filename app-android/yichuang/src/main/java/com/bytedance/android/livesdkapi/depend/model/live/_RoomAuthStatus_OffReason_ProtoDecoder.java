package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _RoomAuthStatus_OffReason_ProtoDecoder implements b<RoomAuthStatus.OffReason> {
    public static RoomAuthStatus.OffReason decodeStatic(g gVar) throws Exception {
        RoomAuthStatus.OffReason offReason = new RoomAuthStatus.OffReason();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return offReason;
            }
            if (b == 1) {
                offReason.gift = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final RoomAuthStatus.OffReason decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
