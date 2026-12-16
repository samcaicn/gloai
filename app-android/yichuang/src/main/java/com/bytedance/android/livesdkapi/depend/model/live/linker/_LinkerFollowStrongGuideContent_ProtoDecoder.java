package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.user.x;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerFollowStrongGuideContent_ProtoDecoder implements b<LinkerFollowStrongGuideContent> {
    public static LinkerFollowStrongGuideContent decodeStatic(g gVar) throws Exception {
        LinkerFollowStrongGuideContent linkerFollowStrongGuideContent = new LinkerFollowStrongGuideContent();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerFollowStrongGuideContent;
            }
            if (b == 1) {
                linkerFollowStrongGuideContent.user = x.a(gVar);
            } else if (b == 2) {
                linkerFollowStrongGuideContent.toUserOpenId = h.d(gVar);
            } else if (b == 3) {
                linkerFollowStrongGuideContent.fromUserType = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerFollowStrongGuideContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
