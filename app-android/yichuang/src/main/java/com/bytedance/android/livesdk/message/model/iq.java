package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.broadcast._StampInfoExtra_ProtoDecoder;

/* compiled from: _StampMessageInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class iq implements com.bytedance.android.tools.pbadapter.a.b<StampMessageInfo> {
    public static StampMessageInfo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        StampMessageInfo stampMessageInfo = new StampMessageInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return stampMessageInfo;
            }
            if (b != 98) {
                switch (b) {
                    case 1:
                        stampMessageInfo.type = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 2:
                        stampMessageInfo.id = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        stampMessageInfo.title = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        stampMessageInfo.openUrl = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        stampMessageInfo.webUrl = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        stampMessageInfo.icon = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 7:
                        stampMessageInfo.status = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 8:
                        stampMessageInfo.description = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        stampMessageInfo.thumbnail = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                stampMessageInfo.extra = _StampInfoExtra_ProtoDecoder.decodeStatic(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final StampMessageInfo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
