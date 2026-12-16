package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _PrizeNoticeMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ht implements com.bytedance.android.tools.pbadapter.a.b<dd> {
    public static dd a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        dd ddVar = new dd();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return ddVar;
            }
            if (b == 1) {
                ddVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                ddVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                ddVar.b = hs.a(gVar);
            } else if (b == 4) {
                ddVar.c = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 5) {
                ddVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dd decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
