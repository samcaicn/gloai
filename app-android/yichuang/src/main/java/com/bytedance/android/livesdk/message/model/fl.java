package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* compiled from: _DailyRankMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fl implements com.bytedance.android.tools.pbadapter.a.b<DailyRankMessage> {
    /* JADX WARN: Type inference failed for: r4v3, types: [com.bytedance.android.livesdk.message.model.fl$1] */
    public static DailyRankMessage a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        DailyRankMessage dailyRankMessage = new DailyRankMessage();
        dailyRankMessage.rankInfos = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        dailyRankMessage.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        dailyRankMessage.content = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        dailyRankMessage.duration = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        dailyRankMessage.afterContent = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        dailyRankMessage.messageType = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case 7:
                        dailyRankMessage.extra = (ac) ZeusTransformUtils.preCheckCast(com.bytedance.android.tools.pbadapter.a.e.a(com.bytedance.android.tools.pbadapter.a.h.d(gVar), new TypeToken<ac>() { // from class: com.bytedance.android.livesdk.message.model.fl.1
                        }.getType()), ac.class, "com.byted.broadcast.lite");
                        break;
                    case 8:
                        dailyRankMessage.style = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        dailyRankMessage.afterDisplayText = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        dailyRankMessage.rank = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 11:
                        dailyRankMessage.contentForDy = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        dailyRankMessage.userSideContent = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 13:
                        dailyRankMessage.contentType = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 14:
                        dailyRankMessage.cityCode = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 15:
                        dailyRankMessage.rankStage = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        dailyRankMessage.rankInfos.add(hv.a(gVar));
                        break;
                    case 17:
                        dailyRankMessage.beginTime = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                        dailyRankMessage.deltaTime = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 19:
                        dailyRankMessage.entranceAppearingText = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case ScreenChatTabResponse.TabItem.STYLE_SEPARATOR /* 20 */:
                        dailyRankMessage.displayTextV2 = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 21:
                        dailyRankMessage.afterDisplayTextV2 = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 22:
                        dailyRankMessage.durationV2 = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return dailyRankMessage;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DailyRankMessage decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
