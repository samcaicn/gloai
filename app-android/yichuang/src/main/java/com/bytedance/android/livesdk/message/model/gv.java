package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _LinkMicGuideMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gv implements com.bytedance.android.tools.pbadapter.a.b<bz> {
    public static bz a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bz bzVar = new bz();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bzVar;
            }
            if (b == 1) {
                bzVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                bzVar.a = gu.a(gVar);
            } else if (b == 3) {
                bzVar.b = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                bzVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bz decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
