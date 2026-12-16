package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.model.live._TeamTask_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _LinkMicBattleTeamTaskMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gr implements com.bytedance.android.tools.pbadapter.a.b<bx> {
    public static bx a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bx bxVar = new bx();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bxVar;
            }
            if (b == 1) {
                bxVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                bxVar.a = _TeamTask_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 3) {
                bxVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bx decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
