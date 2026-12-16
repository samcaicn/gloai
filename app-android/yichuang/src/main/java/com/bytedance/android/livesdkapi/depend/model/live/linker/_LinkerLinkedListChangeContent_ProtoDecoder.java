package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.liveinteract.multianchor.g.n;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerLinkedListChangeContent_ProtoDecoder implements b<LinkerLinkedListChangeContent> {
    public static LinkerLinkedListChangeContent decodeStatic(g gVar) throws Exception {
        LinkerLinkedListChangeContent linkerLinkedListChangeContent = new LinkerLinkedListChangeContent();
        linkerLinkedListChangeContent.mLinkUsers = new ArrayList();
        linkerLinkedListChangeContent.preOnlineUsers = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerLinkedListChangeContent;
            }
            if (b == 1) {
                linkerLinkedListChangeContent.mLinkUsers.add(n.a(gVar));
            } else if (b == 2) {
                linkerLinkedListChangeContent.preOnlineUsers.add(n.a(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerLinkedListChangeContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
