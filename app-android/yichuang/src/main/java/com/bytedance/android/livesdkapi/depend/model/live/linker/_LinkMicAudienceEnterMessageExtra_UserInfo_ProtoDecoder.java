package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkMicAudienceEnterMessageExtra;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkMicAudienceEnterMessageExtra_UserInfo_ProtoDecoder implements b<LinkMicAudienceEnterMessageExtra.UserInfo> {
    public static LinkMicAudienceEnterMessageExtra.UserInfo decodeStatic(g gVar) throws Exception {
        LinkMicAudienceEnterMessageExtra.UserInfo userInfo = new LinkMicAudienceEnterMessageExtra.UserInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return userInfo;
            }
            if (b == 1) {
                userInfo.userId = String.valueOf(h.c(gVar));
            } else if (b == 2) {
                userInfo.fanTicket = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkMicAudienceEnterMessageExtra.UserInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
