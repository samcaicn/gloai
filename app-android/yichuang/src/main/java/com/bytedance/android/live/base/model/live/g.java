package com.bytedance.android.live.base.model.live;

import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _RoomViewStats_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class g implements com.bytedance.android.tools.pbadapter.a.b<RoomViewStats> {
    public static RoomViewStats a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        RoomViewStats roomViewStats = new RoomViewStats();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        roomViewStats.isHidden = h.a(gVar);
                        break;
                    case 2:
                        roomViewStats.displayShort = h.d(gVar);
                        break;
                    case 3:
                        roomViewStats.displayMiddle = h.d(gVar);
                        break;
                    case 4:
                        roomViewStats.displayLong = h.d(gVar);
                        break;
                    case 5:
                        roomViewStats.displayValue = h.c(gVar);
                        break;
                    case 6:
                        roomViewStats.displayVersion = h.c(gVar);
                        break;
                    case 7:
                        roomViewStats.incremental = h.a(gVar);
                        break;
                    case 8:
                        roomViewStats.displayType = h.b(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return roomViewStats;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final RoomViewStats decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
