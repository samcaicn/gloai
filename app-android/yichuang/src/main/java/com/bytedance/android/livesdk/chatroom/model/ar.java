package com.bytedance.android.livesdk.chatroom.model;

import java.util.HashMap;

/* compiled from: _LiveRoomIDData_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ar implements com.bytedance.android.tools.pbadapter.a.b<LiveRoomIDData> {
    public static LiveRoomIDData a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        LiveRoomIDData liveRoomIDData = new LiveRoomIDData();
        liveRoomIDData.roomIds = new HashMap();
        liveRoomIDData.roomIdStr = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return liveRoomIDData;
            }
            String str = null;
            if (b == 1) {
                long a2 = gVar.a();
                Long l = null;
                while (true) {
                    int b2 = gVar.b();
                    if (b2 == -1) {
                        break;
                    }
                    if (b2 == 1) {
                        str = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                    } else if (b2 == 2) {
                        l = Long.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar));
                    }
                }
                gVar.a(a2);
                if (str == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (l == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                liveRoomIDData.roomIds.put(str, l);
            } else if (b == 2) {
                long a3 = gVar.a();
                String str2 = null;
                while (true) {
                    int b3 = gVar.b();
                    if (b3 == -1) {
                        break;
                    }
                    if (b3 == 1) {
                        str = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                    } else if (b3 == 2) {
                        str2 = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                    }
                }
                gVar.a(a3);
                if (str == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (str2 == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                liveRoomIDData.roomIdStr.put(str, str2);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final LiveRoomIDData decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
