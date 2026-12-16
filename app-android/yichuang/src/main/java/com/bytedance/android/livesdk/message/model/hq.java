package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _OfficialChannelForUserMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hq implements com.bytedance.android.tools.pbadapter.a.b<cy> {
    public static cy a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        cy cyVar = new cy();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return cyVar;
            }
            if (b == 1) {
                cyVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                cyVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                cyVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                cyVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 5) {
                cyVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cy decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
