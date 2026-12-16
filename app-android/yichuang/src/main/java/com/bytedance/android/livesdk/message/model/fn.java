package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _FansclubMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fn implements com.bytedance.android.tools.pbadapter.a.b<an> {
    public static an a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        an anVar = new an();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return anVar;
            }
            if (b == 1) {
                anVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                anVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 3) {
                anVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 4) {
                anVar.c = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 5) {
                anVar.d = fo.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final an decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
