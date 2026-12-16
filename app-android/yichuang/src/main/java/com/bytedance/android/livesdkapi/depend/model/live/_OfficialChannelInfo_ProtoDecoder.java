package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.x;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _OfficialChannelInfo_ProtoDecoder implements b<OfficialChannelInfo> {
    public static OfficialChannelInfo decodeStatic(g gVar) throws Exception {
        OfficialChannelInfo officialChannelInfo = new OfficialChannelInfo();
        officialChannelInfo.delayEnterTime = new HashMap();
        officialChannelInfo.hostUids = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        officialChannelInfo.channelUser = x.a(gVar);
                        break;
                    case 2:
                        officialChannelInfo.channelName = h.d(gVar);
                        break;
                    case 3:
                        officialChannelInfo.channelIntroduction = h.d(gVar);
                        break;
                    case 4:
                        officialChannelInfo.endTimeStamp = h.c(gVar);
                        break;
                    case 5:
                        officialChannelInfo.forbiddenBeforeEnd = h.c(gVar);
                        break;
                    case 6:
                    default:
                        h.f(gVar);
                        break;
                    case 7:
                        officialChannelInfo.maxEnterTime = h.c(gVar);
                        break;
                    case 8:
                        officialChannelInfo.maxNextTime = h.c(gVar);
                        break;
                    case 9:
                        long a2 = gVar.a();
                        Long l = null;
                        Long l2 = null;
                        while (true) {
                            int b2 = gVar.b();
                            if (b2 == -1) {
                                gVar.a(a2);
                                if (l == null) {
                                    throw new IllegalStateException("Map key must not be null!");
                                }
                                if (l2 == null) {
                                    throw new IllegalStateException("Map value must not be null!");
                                }
                                officialChannelInfo.delayEnterTime.put(l, l2);
                                break;
                            } else if (b2 == 1) {
                                l = Long.valueOf(h.c(gVar));
                            } else if (b2 == 2) {
                                l2 = Long.valueOf(h.c(gVar));
                            }
                        }
                    case 10:
                        officialChannelInfo.hasHostPermission = h.a(gVar);
                        break;
                    case 11:
                        officialChannelInfo.backupRoomId = h.c(gVar);
                        break;
                    case 12:
                        officialChannelInfo.livingUser = x.a(gVar);
                        break;
                    case 13:
                        officialChannelInfo.canAcceptGift = h.a(gVar);
                        break;
                    case 14:
                        officialChannelInfo.hostUids.add(h.d(gVar));
                        break;
                }
            } else {
                gVar.a(a);
                return officialChannelInfo;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final OfficialChannelInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
