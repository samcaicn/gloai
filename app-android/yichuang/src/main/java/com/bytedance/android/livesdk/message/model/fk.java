package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _ControlMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fk implements com.bytedance.android.tools.pbadapter.a.b<aa> {
    public static aa a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        aa aaVar = new aa();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aaVar;
            }
            if (b == 1) {
                aaVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                aaVar.a = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                aaVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 4) {
                aaVar.c = fj.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final aa decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
