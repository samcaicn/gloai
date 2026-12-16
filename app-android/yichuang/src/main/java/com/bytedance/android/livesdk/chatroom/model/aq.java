package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.message.model.hm;

/* compiled from: _EnterRoomExtra_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class aq implements com.bytedance.android.tools.pbadapter.a.b<EnterRoomExtra> {
    public static EnterRoomExtra a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        EnterRoomExtra enterRoomExtra = new EnterRoomExtra();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return enterRoomExtra;
            }
            if (b == 1) {
                enterRoomExtra.diggColor = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 2) {
                enterRoomExtra.payScores = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                enterRoomExtra.memberMessage = hm.a(gVar);
            } else if (b == 4) {
                enterRoomExtra.isOfficialChannel = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final EnterRoomExtra decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
