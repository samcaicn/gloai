package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkMicAudienceEnterMessageExtra_ProtoDecoder implements b<LinkMicAudienceEnterMessageExtra> {
    public static LinkMicAudienceEnterMessageExtra decodeStatic(g gVar) throws Exception {
        LinkMicAudienceEnterMessageExtra linkMicAudienceEnterMessageExtra = new LinkMicAudienceEnterMessageExtra();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkMicAudienceEnterMessageExtra;
            }
            if (b == 1) {
                linkMicAudienceEnterMessageExtra.enterUser = _LinkMicAudienceEnterMessageExtra_UserInfo_ProtoDecoder.decodeStatic(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkMicAudienceEnterMessageExtra decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
