package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerReplyContent_ProtoDecoder implements b<LinkerReplyContent> {
    public static LinkerReplyContent decodeStatic(g gVar) throws Exception {
        LinkerReplyContent linkerReplyContent = new LinkerReplyContent();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        linkerReplyContent.fromUserId = h.d(gVar);
                        break;
                    case 2:
                        linkerReplyContent.fromRoomId = h.c(gVar);
                        break;
                    case 3:
                        linkerReplyContent.fromLinkmicInfo = _LinkmicInfo_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 4:
                        linkerReplyContent.toUserId = h.d(gVar);
                        break;
                    case 5:
                        linkerReplyContent.toLinkmicInfo = _LinkmicInfo_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 6:
                        linkerReplyContent.linkType = (int) h.c(gVar);
                        break;
                    case 7:
                        linkerReplyContent.replyStatus = (int) h.c(gVar);
                        break;
                    case 8:
                        linkerReplyContent.linkerSetting = _LinkerSetting_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 9:
                        linkerReplyContent.bizJoinChannel = h.a(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return linkerReplyContent;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerReplyContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
