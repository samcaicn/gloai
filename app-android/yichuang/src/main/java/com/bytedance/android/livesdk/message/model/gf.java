package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _LikeMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gf implements com.bytedance.android.tools.pbadapter.a.b<bk> {
    public static bk a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bk bkVar = new bk();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        bkVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        bkVar.e = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        bkVar.d = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        bkVar.a = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        bkVar.b = com.bytedance.android.live.base.model.user.x.a(gVar);
                        break;
                    case 6:
                        bkVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return bkVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bk decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
