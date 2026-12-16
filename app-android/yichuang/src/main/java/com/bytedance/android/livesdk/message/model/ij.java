package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model._FlexImageModel_ProtoDecoder;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _RoomPushMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ij implements com.bytedance.android.tools.pbadapter.a.b<eb> {
    public static eb a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        eb ebVar = new eb();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return ebVar;
            }
            if (b == 1) {
                ebVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 3) {
                ebVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 6) {
                ebVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 7) {
                ebVar.f = String.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar));
            } else if (b == 8) {
                ebVar.g = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                switch (b) {
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        ebVar.j = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 11:
                        ebVar.i = _FlexImageModel_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        ebVar.k = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final eb decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
