package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _OChannelModifyMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ho implements com.bytedance.android.tools.pbadapter.a.b<cw> {
    public static cw a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        cw cwVar = new cw();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return cwVar;
            }
            if (b == 1) {
                cwVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                cwVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                cwVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                cwVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cw decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
