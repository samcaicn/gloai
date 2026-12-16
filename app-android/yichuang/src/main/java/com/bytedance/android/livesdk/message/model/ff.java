package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _ChatMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ff implements com.bytedance.android.tools.pbadapter.a.b<s> {
    public static s a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        s sVar = new s();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return sVar;
            }
            if (b == 1) {
                sVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                sVar.b = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 3) {
                sVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final s decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
