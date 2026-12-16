package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* compiled from: _GiftResultData_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class p implements com.bytedance.android.tools.pbadapter.a.b<g> {
    public static g a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        g gVar2 = new g();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        gVar2.a = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        gVar2.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        gVar2.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        gVar2.d = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        gVar2.e = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        gVar2.f = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        gVar2.g = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                        gVar2.h = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        gVar2.i = _GiftBanner_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        gVar2.k = _GiftExtraInfo_ProtoDecoder.decodeStatic(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return gVar2;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final g decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
