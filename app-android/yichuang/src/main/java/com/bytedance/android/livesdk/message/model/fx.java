package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model._Gift_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._PublicAreaCommon_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* compiled from: _GiftMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fx implements com.bytedance.android.tools.pbadapter.a.b<bb> {
    public static bb a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bb bbVar = new bb();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        bbVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        bbVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        bbVar.e = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        bbVar.i = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        bbVar.d = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        bbVar.h = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        bbVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
                        break;
                    case 8:
                        bbVar.b = com.bytedance.android.live.base.model.user.x.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        bbVar.g = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        bbVar.k = iv.a(gVar);
                        break;
                    case 11:
                        bbVar.j = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                    case 17:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case 13:
                        bbVar.f = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 14:
                        bbVar.n = fw.a(gVar);
                        break;
                    case 15:
                        bbVar.o = _Gift_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        bbVar.p = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                        bbVar.l = _PublicAreaCommon_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 19:
                        bbVar.q = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case ScreenChatTabResponse.TabItem.STYLE_SEPARATOR /* 20 */:
                        bbVar.r = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return bbVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bb decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
