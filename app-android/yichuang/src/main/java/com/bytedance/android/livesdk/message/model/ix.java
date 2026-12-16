package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _ToolBarControlMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ix implements com.bytedance.android.tools.pbadapter.a.b<en> {
    public static en a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        en enVar = new en();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return enVar;
            }
            if (b != 99) {
                switch (b) {
                    case 1:
                        enVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        enVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 3:
                        enVar.h = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 4:
                        enVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 5:
                        enVar.c = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 6:
                        enVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 7:
                        enVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 8:
                        enVar.e = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        enVar.i = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                enVar.g = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final en decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
