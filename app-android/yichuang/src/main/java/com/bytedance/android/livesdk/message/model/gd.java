package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _InRoomBannerMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gd implements com.bytedance.android.tools.pbadapter.a.b<bh> {
    public static bh a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bh bhVar = new bh();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bhVar;
            }
            if (b == 1) {
                bhVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                bhVar.a = com.bytedance.android.tools.pbadapter.a.e.a(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
            } else if (b == 3) {
                bhVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bh decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
