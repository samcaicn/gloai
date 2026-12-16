package com.bytedance.android.livesdk.chatroom.g.a;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live._BattleRivalTag_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._BattleStarActivityGradeMedal_ProtoDecoder;
import java.util.ArrayList;

/* compiled from: _BattleRival_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ac implements com.bytedance.android.tools.pbadapter.a.b<j> {
    public static j a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        j jVar = new j();
        jVar.e = new ArrayList();
        jVar.d = new ArrayList();
        jVar.c = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 2:
                        jVar.b = ae.a(gVar);
                        break;
                    case 3:
                        jVar.c.add(_BattleRivalTag_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 4:
                        jVar.d.add(_BattleRivalTag_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 5:
                        jVar.e.add(_BattleRivalTag_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 6:
                        jVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 7:
                        jVar.g = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 8:
                        jVar.i = _BattleStarActivityGradeMedal_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        jVar.h = ab.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return jVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final j decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
