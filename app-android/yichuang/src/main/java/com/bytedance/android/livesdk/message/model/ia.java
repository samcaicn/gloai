package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* compiled from: _RemindMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ia implements com.bytedance.android.tools.pbadapter.a.b<dp> {
    public static dp a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        dp dpVar = new dp();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        dpVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        dpVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        dpVar.b = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        dpVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        dpVar.d = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 6:
                        dpVar.e = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 7:
                        dpVar.f = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 8:
                        dpVar.g = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        dpVar.h = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        dpVar.i = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 11:
                        dpVar.j = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        dpVar.m = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 13:
                        dpVar.k = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 14:
                        dpVar.l = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return dpVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dp decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
