package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;
import java.util.HashMap;

/* compiled from: _WebcastEnterMessage_EffectConfigBean_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class je implements com.bytedance.android.tools.pbadapter.a.b<ex.a> {
    public static ex.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ex.a aVar = new ex.a();
        aVar.n = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.a = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 2:
                        aVar.b = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 3:
                        aVar.d = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        aVar.c = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 5:
                        aVar.e = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 6:
                        aVar.f = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 7:
                        aVar.g = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                        aVar.i = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                    case 13:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        aVar.j = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 11:
                        aVar.k = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        aVar.l = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 14:
                        aVar.h = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 15:
                        aVar.m = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        long a2 = gVar.a();
                        String str = null;
                        String str2 = null;
                        while (true) {
                            int b2 = gVar.b();
                            if (b2 == -1) {
                                gVar.a(a2);
                                if (str == null) {
                                    throw new IllegalStateException("Map key must not be null!");
                                }
                                if (str2 == null) {
                                    throw new IllegalStateException("Map value must not be null!");
                                }
                                aVar.n.put(str, str2);
                                break;
                            } else if (b2 == 1) {
                                str = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                            } else if (b2 == 2) {
                                str2 = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                            }
                        }
                }
            } else {
                gVar.a(a);
                return aVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ex.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
