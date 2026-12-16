package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGradeChange;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live._BattleOperationalPlay_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._BattleSetting_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._BattleStarActivityGradeChange_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._BattleUserInfo_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.HashMap;

/* compiled from: _LinkMicBattleFinishMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gl implements com.bytedance.android.tools.pbadapter.a.b<bo> {
    public static bo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bo boVar = new bo();
        boVar.h = new HashMap();
        boVar.b = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return boVar;
            }
            if (b == 1) {
                boVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                boVar.a = _BattleSetting_ProtoDecoder.decodeStatic(gVar);
            } else {
                String str = null;
                switch (b) {
                    case 6:
                        long a2 = gVar.a();
                        BattleStarActivityGradeChange battleStarActivityGradeChange = null;
                        while (true) {
                            int b2 = gVar.b();
                            if (b2 == -1) {
                                gVar.a(a2);
                                if (str == null) {
                                    throw new IllegalStateException("Map key must not be null!");
                                }
                                if (battleStarActivityGradeChange == null) {
                                    throw new IllegalStateException("Map value must not be null!");
                                }
                                boVar.b.put(str, battleStarActivityGradeChange);
                                break;
                            } else if (b2 == 1) {
                                str = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                            } else if (b2 == 2) {
                                battleStarActivityGradeChange = _BattleStarActivityGradeChange_ProtoDecoder.decodeStatic(gVar);
                            }
                        }
                    case 7:
                        boVar.c = _BattleOperationalPlay_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 8:
                        boVar.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        boVar.e = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        boVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 11:
                        boVar.g = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        long a3 = gVar.a();
                        BattleUserInfo battleUserInfo = null;
                        while (true) {
                            int b3 = gVar.b();
                            if (b3 == -1) {
                                gVar.a(a3);
                                if (str == null) {
                                    throw new IllegalStateException("Map key must not be null!");
                                }
                                if (battleUserInfo == null) {
                                    throw new IllegalStateException("Map value must not be null!");
                                }
                                boVar.h.put(str, battleUserInfo);
                                break;
                            } else if (b3 == 1) {
                                str = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                            } else if (b3 == 2) {
                                battleUserInfo = _BattleUserInfo_ProtoDecoder.decodeStatic(gVar);
                            }
                        }
                    case 13:
                        boVar.i = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
