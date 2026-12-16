package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _FollowGuideMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fp implements com.bytedance.android.tools.pbadapter.a.b<ap> {
    public static ap a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ap apVar = new ap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        apVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        apVar.c = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 3:
                        apVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        apVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        apVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        apVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        apVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return apVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ap decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
