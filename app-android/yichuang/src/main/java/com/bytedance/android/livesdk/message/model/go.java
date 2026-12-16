package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live._BattleMode_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._BattleOperationalPlay_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._BattleSetting_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._BattleTask_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._BattleUserInfo_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.HashMap;

/* compiled from: _LinkMicBattleMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class go implements com.bytedance.android.tools.pbadapter.a.b<br> {
    public static br a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        br brVar = new br();
        brVar.e = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        brVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        brVar.a = _BattleSetting_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 3:
                        brVar.b = _BattleMode_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 4:
                        brVar.c = _BattleTask_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 5:
                        brVar.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 6:
                        long a2 = gVar.a();
                        String str = null;
                        BattleUserInfo battleUserInfo = null;
                        while (true) {
                            int b2 = gVar.b();
                            if (b2 == -1) {
                                gVar.a(a2);
                                if (str == null) {
                                    throw new IllegalStateException("Map key must not be null!");
                                }
                                if (battleUserInfo == null) {
                                    throw new IllegalStateException("Map value must not be null!");
                                }
                                brVar.e.put(str, battleUserInfo);
                                break;
                            } else if (b2 == 1) {
                                str = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                            } else if (b2 == 2) {
                                battleUserInfo = _BattleUserInfo_ProtoDecoder.decodeStatic(gVar);
                            }
                        }
                    case 7:
                        brVar.f = _BattleOperationalPlay_ProtoDecoder.decodeStatic(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return brVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final br decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
