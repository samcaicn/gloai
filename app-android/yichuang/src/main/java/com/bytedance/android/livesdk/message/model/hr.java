package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._PublicAreaCommon_ProtoDecoder;

/* compiled from: _PrivilegeScreenChatMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hr implements com.bytedance.android.tools.pbadapter.a.b<dc> {
    public static dc a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        dc dcVar = new dc();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return dcVar;
            }
            if (b == 1) {
                dcVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                dcVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 3) {
                dcVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 4) {
                dcVar.c = _PublicAreaCommon_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 5) {
                dcVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dc decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
