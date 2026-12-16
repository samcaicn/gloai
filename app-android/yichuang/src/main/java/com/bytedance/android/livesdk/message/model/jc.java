package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _TrackReportMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class jc implements com.bytedance.android.tools.pbadapter.a.b<ep> {
    public static ep a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ep epVar = new ep();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return epVar;
            }
            if (b == 1) {
                epVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                epVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 3) {
                epVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                epVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 5) {
                epVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 255) {
                epVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ep decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
