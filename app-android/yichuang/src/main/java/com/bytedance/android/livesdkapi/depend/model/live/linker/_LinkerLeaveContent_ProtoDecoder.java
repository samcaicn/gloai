package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.liveinteract.multianchor.g.n;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerLeaveContent_ProtoDecoder implements b<LinkerLeaveContent> {
    public static LinkerLeaveContent decodeStatic(g gVar) throws Exception {
        LinkerLeaveContent linkerLeaveContent = new LinkerLeaveContent();
        linkerLeaveContent.mLinkUsers = new ArrayList();
        linkerLeaveContent.preOnlineUsers = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerLeaveContent;
            }
            if (b == 1) {
                linkerLeaveContent.mUserId = h.d(gVar);
            } else if (b == 2) {
                linkerLeaveContent.mLinkUsers.add(n.a(gVar));
            } else if (b == 4) {
                linkerLeaveContent.preOnlineUsers.add(n.a(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerLeaveContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
