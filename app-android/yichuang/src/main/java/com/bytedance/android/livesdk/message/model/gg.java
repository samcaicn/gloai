package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _LinkBattleNotifyMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gg implements com.bytedance.android.tools.pbadapter.a.b<bl> {
    public static bl a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bl blVar = new bl();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return blVar;
            }
            if (b == 1) {
                blVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                blVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 3) {
                blVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 4) {
                blVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bl decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
