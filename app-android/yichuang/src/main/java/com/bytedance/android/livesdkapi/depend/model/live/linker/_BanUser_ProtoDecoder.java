package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BanUser_ProtoDecoder implements b<BanUser> {
    public static BanUser decodeStatic(g gVar) throws Exception {
        BanUser banUser = new BanUser();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return banUser;
            }
            if (b == 2) {
                banUser.reason = h.d(gVar);
            } else if (b == 3) {
                banUser.url = h.d(gVar);
            } else if (b == 4) {
                banUser.anchorExplain = h.d(gVar);
            } else if (b == 5) {
                banUser.audienceExplain = h.d(gVar);
            } else if (b == 6) {
                banUser.userId = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BanUser decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
