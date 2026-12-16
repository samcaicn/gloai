package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _UserPrivilegeChangeMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class jd implements com.bytedance.android.tools.pbadapter.a.b<et> {
    public static et a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        et etVar = new et();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return etVar;
            }
            if (b == 1) {
                etVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                etVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 3) {
                etVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 4) {
                etVar.c = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 5) {
                etVar.d = com.bytedance.android.live.base.model.m.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final et decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
