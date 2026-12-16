package com.bytedance.android.live.base.model.live;

import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _RoomStats_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class f implements com.bytedance.android.tools.pbadapter.a.b<RoomStats> {
    public static RoomStats a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        RoomStats roomStats = new RoomStats();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return roomStats;
            }
            if (b2 == 1) {
                roomStats.ticket = h.c(gVar);
            } else if (b2 == 2) {
                roomStats.totalUser = (int) h.c(gVar);
            } else if (b2 == 3) {
                roomStats.totalUserDesp = h.d(gVar);
            } else if (b2 == 8) {
                roomStats.totalUserStr = h.d(gVar);
            } else if (b2 == 9) {
                roomStats.userCountStr = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final RoomStats decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
