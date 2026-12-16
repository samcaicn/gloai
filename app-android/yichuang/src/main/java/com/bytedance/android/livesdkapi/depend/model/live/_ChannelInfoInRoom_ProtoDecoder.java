package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _ChannelInfoInRoom_ProtoDecoder implements b<ChannelInfoInRoom> {
    public static ChannelInfoInRoom decodeStatic(g gVar) throws Exception {
        ChannelInfoInRoom channelInfoInRoom = new ChannelInfoInRoom();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return channelInfoInRoom;
            }
            if (b == 1) {
                channelInfoInRoom.layout = (int) h.c(gVar);
            } else if (b == 2) {
                channelInfoInRoom.vendor = (int) h.c(gVar);
            } else if (b == 3) {
                channelInfoInRoom.dimension = (int) h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final ChannelInfoInRoom decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
