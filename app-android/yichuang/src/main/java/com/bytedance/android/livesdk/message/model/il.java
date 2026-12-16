package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.ArrayList;

/* compiled from: _RoomUserSeqMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class il implements com.bytedance.android.tools.pbadapter.a.b<ee> {
    public static ee a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ee eeVar = new ee();
        eeVar.b = new ArrayList();
        eeVar.d = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        eeVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        eeVar.b.add(fi.a(gVar));
                        break;
                    case 3:
                        eeVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        eeVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        eeVar.d.add(fi.a(gVar));
                        break;
                    case 6:
                        eeVar.e = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        eeVar.f = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                        eeVar.g = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        eeVar.h = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        eeVar.i = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 11:
                        eeVar.j = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return eeVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ee decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
