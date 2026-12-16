package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _RoomLinkInfo_ProtoDecoder implements b<RoomLinkInfo> {
    public static RoomLinkInfo decodeStatic(g gVar) throws Exception {
        RoomLinkInfo roomLinkInfo = new RoomLinkInfo();
        roomLinkInfo.battleScorePairList = new ArrayList();
        roomLinkInfo.mvpListInfoList = new ArrayList();
        roomLinkInfo.anchors = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return roomLinkInfo;
            }
            if (b == 1) {
                roomLinkInfo.channelId = h.c(gVar);
            } else if (b == 2) {
                roomLinkInfo.channelInfo = _ChannelInfoInRoom_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 3) {
                roomLinkInfo.battleScorePairList.add(_BattleScorePairInRoom_ProtoDecoder.decodeStatic(gVar));
            } else if (b == 4) {
                roomLinkInfo.battleSetting = _BattleSettingInRoom_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 5) {
                roomLinkInfo.guestId = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final RoomLinkInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
