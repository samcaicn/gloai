package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.user.x;
import com.bytedance.android.livesdkapi.depend.model.live._BattleMode_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._BattleScorePairInRoom_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._BattleSetting_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live._ChannelInfo_ProtoDecoder;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BattleStatsMeta_ProtoDecoder implements b<BattleStatsMeta> {
    public static BattleStatsMeta decodeStatic(g gVar) throws Exception {
        BattleStatsMeta battleStatsMeta = new BattleStatsMeta();
        battleStatsMeta.battleScorePairList = new ArrayList();
        battleStatsMeta.mvpListInfoList = new ArrayList();
        battleStatsMeta.anchors = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        battleStatsMeta.channelId = h.c(gVar);
                        break;
                    case 2:
                        battleStatsMeta.battleId = h.c(gVar);
                        break;
                    case 3:
                        battleStatsMeta.battleMode = _BattleMode_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 4:
                        battleStatsMeta.battleSetting = _BattleSetting_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 5:
                        battleStatsMeta.mvpListInfoList.add(_BattleArmy_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 6:
                        battleStatsMeta.channelInfo = _ChannelInfo_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 7:
                        battleStatsMeta.battleScorePairList.add(_BattleScorePairInRoom_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 8:
                        battleStatsMeta.anchors.add(x.a(gVar));
                        break;
                    case 9:
                        battleStatsMeta.loserId = h.d(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return battleStatsMeta;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BattleStatsMeta decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
