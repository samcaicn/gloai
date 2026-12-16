package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _OpenLightRoom_ProtoDecoder implements b<OpenLightRoom> {
    public static OpenLightRoom decodeStatic(g gVar) throws Exception {
        OpenLightRoom openLightRoom = new OpenLightRoom();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return openLightRoom;
            }
            if (b == 1) {
                openLightRoom.open_room_id = h.d(gVar);
            } else if (b == 2) {
                openLightRoom.rtmp_push_url = h.d(gVar);
            } else if (b == 3) {
                openLightRoom.rtmp_pull_url = h.d(gVar);
            } else if (b == 4) {
                openLightRoom.room_id = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final OpenLightRoom decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
