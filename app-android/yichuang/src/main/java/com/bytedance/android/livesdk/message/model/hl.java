package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.ArrayList;

/* compiled from: _LuckyBoxMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hl implements com.bytedance.android.tools.pbadapter.a.b<cm> {
    public static cm a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        cm cmVar = new cm();
        cmVar.j = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        cmVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        cmVar.g = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        cmVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        cmVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        cmVar.d = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        cmVar.e = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        cmVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 8:
                        cmVar.i = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        cmVar.k = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        cmVar.l = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 11:
                        cmVar.h = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        cmVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
                        break;
                    case 13:
                        cmVar.j.add(com.bytedance.android.livesdk.chatroom.model.az.a(gVar));
                        break;
                    case 14:
                        cmVar.m = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 15:
                        cmVar.n = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        cmVar.o = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 17:
                        cmVar.p = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                        cmVar.q = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 19:
                        cmVar.s = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case ScreenChatTabResponse.TabItem.STYLE_SEPARATOR /* 20 */:
                        cmVar.t = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 21:
                        cmVar.u = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 22:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case 23:
                        cmVar.v = com.bytedance.android.livesdk.chatroom.model.ay.a(gVar);
                        break;
                    case 24:
                        cmVar.w = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return cmVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cm decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
