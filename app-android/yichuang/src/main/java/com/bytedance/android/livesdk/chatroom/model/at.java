package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import java.util.ArrayList;

/* compiled from: _LuckyBoxResponse_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class at implements com.bytedance.android.tools.pbadapter.a.b<ac> {
    public static ac a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ac acVar = new ac();
        acVar.j = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        acVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
                        break;
                    case 2:
                        acVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        acVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        acVar.d = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        acVar.e = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 6:
                        acVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 7:
                        acVar.g = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        acVar.k = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        acVar.l = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 11:
                        acVar.h = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        acVar.i = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 13:
                        acVar.j.add(as.a(gVar));
                        break;
                    case 14:
                        acVar.m = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 15:
                        acVar.n = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        acVar.o = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 17:
                        acVar.p = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                        acVar.q = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 19:
                        acVar.r = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case ScreenChatTabResponse.TabItem.STYLE_SEPARATOR /* 20 */:
                        acVar.s = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 21:
                        acVar.t = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 22:
                        acVar.u = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return acVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ac decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
