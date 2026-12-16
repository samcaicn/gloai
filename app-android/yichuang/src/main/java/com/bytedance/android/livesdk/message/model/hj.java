package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _LotteryEventMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hj implements com.bytedance.android.tools.pbadapter.a.b<LotteryEventMessage> {
    public static LotteryEventMessage a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        LotteryEventMessage lotteryEventMessage = new LotteryEventMessage();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        lotteryEventMessage.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        lotteryEventMessage.lotteryId = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        lotteryEventMessage.lotteryStatus = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 4:
                        lotteryEventMessage.lotteryStartTime = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        lotteryEventMessage.lotteryDrawTime = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        lotteryEventMessage.lotteryCurrentTime = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        lotteryEventMessage.lotteryRulePageScheme = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 8:
                        lotteryEventMessage.prizeType = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        lotteryEventMessage.lotteryAuditFailureReason = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return lotteryEventMessage;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final LotteryEventMessage decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
