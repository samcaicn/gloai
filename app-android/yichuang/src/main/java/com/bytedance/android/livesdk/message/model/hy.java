package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.ArrayList;

/* compiled from: _RecommendUserMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hy implements com.bytedance.android.tools.pbadapter.a.b<dm> {
    public static dm a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        dm dmVar = new dm();
        dmVar.b = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        dmVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        dmVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        dmVar.b.add(hx.a(gVar));
                        break;
                    case 4:
                        dmVar.c = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 5:
                        dmVar.d = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 6:
                        dmVar.e = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        dmVar.f = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                        dmVar.g = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        dmVar.h = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        dmVar.i = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return dmVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dm decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
