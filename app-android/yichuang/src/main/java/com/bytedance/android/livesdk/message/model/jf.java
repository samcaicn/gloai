package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* compiled from: _WebcastEnterMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class jf implements com.bytedance.android.tools.pbadapter.a.b<ex> {
    public static ex a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ex exVar = new ex();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return exVar;
            }
            if (b == 1) {
                exVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                exVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 3) {
                exVar.b = je.a(gVar);
            } else if (b == 4) {
                exVar.c = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 5) {
                exVar.d = _Text_ProtoDecoder.decodeStatic(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ex decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
