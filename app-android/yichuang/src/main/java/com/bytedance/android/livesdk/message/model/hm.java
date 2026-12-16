package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _MemberMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hm implements com.bytedance.android.tools.pbadapter.a.b<cp> {
    public static cp a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        cp cpVar = new cp();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return cpVar;
            }
            if (b == 1) {
                cpVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                cpVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 3) {
                cpVar.c = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 4) {
                cpVar.b = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cp decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
