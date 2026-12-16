package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _CommonToastMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fh implements com.bytedance.android.tools.pbadapter.a.b<y> {
    public static y a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        y yVar = new y();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        yVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        yVar.a = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 3:
                        yVar.b = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 4:
                        yVar.c = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        yVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        yVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 7:
                        yVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 8:
                        yVar.g = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        yVar.h = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        yVar.i = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 11:
                        yVar.j = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        yVar.k = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return yVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final y decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
