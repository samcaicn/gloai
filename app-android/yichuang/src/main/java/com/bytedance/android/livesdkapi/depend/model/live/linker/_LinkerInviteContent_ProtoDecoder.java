package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerInviteContent_ProtoDecoder implements b<LinkerInviteContent> {
    public static LinkerInviteContent decodeStatic(g gVar) throws Exception {
        LinkerInviteContent linkerInviteContent = new LinkerInviteContent();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        linkerInviteContent.fromUserId = h.d(gVar);
                        break;
                    case 2:
                        linkerInviteContent.fromRoomId = h.c(gVar);
                        break;
                    case 3:
                        linkerInviteContent.toRtcExtInfo = h.d(gVar);
                        break;
                    case 4:
                        linkerInviteContent.rtcJoinChannel = h.a(gVar);
                        break;
                    case 5:
                        linkerInviteContent.vendor = (int) h.c(gVar);
                        break;
                    case 6:
                        linkerInviteContent.toLinkmicIdStr = h.d(gVar);
                        break;
                    case 7:
                        linkerInviteContent.rtcPushStream = h.a(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return linkerInviteContent;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerInviteContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
