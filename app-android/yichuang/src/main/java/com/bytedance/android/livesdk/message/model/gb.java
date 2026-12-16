package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _GuideMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gb implements com.bytedance.android.tools.pbadapter.a.b<bf> {
    public static bf a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bf bfVar = new bf();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bfVar;
            }
            if (b == 1) {
                bfVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                bfVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                bfVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                bfVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bf decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
