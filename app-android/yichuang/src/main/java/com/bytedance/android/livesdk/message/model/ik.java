package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _RoomStatsMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ik implements com.bytedance.android.tools.pbadapter.a.b<RoomStatsMessage> {
    public static RoomStatsMessage a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        RoomStatsMessage roomStatsMessage = new RoomStatsMessage();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        roomStatsMessage.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        roomStatsMessage.displayShort = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        roomStatsMessage.displayMiddle = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        roomStatsMessage.displayLong = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        roomStatsMessage.displayValue = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        roomStatsMessage.displayVersion = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        roomStatsMessage.f = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 8:
                        roomStatsMessage.is_hidden = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        roomStatsMessage.total = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        roomStatsMessage.h = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return roomStatsMessage;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final RoomStatsMessage decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
