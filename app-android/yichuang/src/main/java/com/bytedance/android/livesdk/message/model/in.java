package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._PublicAreaCommon_ProtoDecoder;

/* compiled from: _ScreenMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class in implements com.bytedance.android.tools.pbadapter.a.b<eg> {
    public static eg a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        eg egVar = new eg();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        egVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        egVar.c = com.bytedance.android.live.base.model.user.x.a(gVar);
                        break;
                    case 3:
                        egVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        egVar.d = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        egVar.e = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        egVar.f = fe.a(gVar);
                        break;
                    case 7:
                        egVar.g = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 8:
                        egVar.h = _PublicAreaCommon_ProtoDecoder.decodeStatic(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return egVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final eg decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
