package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _SocialMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ip implements com.bytedance.android.tools.pbadapter.a.b<ei> {
    public static ei a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ei eiVar = new ei();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return eiVar;
            }
            if (b == 1) {
                eiVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                eiVar.b = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 3) {
                eiVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                eiVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 5) {
                eiVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ei decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
