package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _AudioChatMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fb implements com.bytedance.android.tools.pbadapter.a.b<d> {
    public static d a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        d dVar = new d();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return dVar;
            }
            if (b == 1) {
                dVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                dVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 3) {
                dVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 4) {
                dVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 5) {
                dVar.e = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final d decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
