package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _GamePromoteMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fv implements com.bytedance.android.tools.pbadapter.a.b<GamePromoteMessage> {
    public static GamePromoteMessage a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        GamePromoteMessage gamePromoteMessage = new GamePromoteMessage();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return gamePromoteMessage;
            }
            if (b == 1) {
                gamePromoteMessage.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                gamePromoteMessage.a = fu.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final GamePromoteMessage decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
