package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.liveinteract.multianchor.g.n;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerUpdateUserContent_ProtoDecoder implements b<LinkerUpdateUserContent> {
    public static LinkerUpdateUserContent decodeStatic(g gVar) throws Exception {
        LinkerUpdateUserContent linkerUpdateUserContent = new LinkerUpdateUserContent();
        linkerUpdateUserContent.mLinkUsers = new ArrayList();
        linkerUpdateUserContent.updateInfo = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerUpdateUserContent;
            }
            if (b == 1) {
                linkerUpdateUserContent.fromUserId = h.d(gVar);
            } else if (b == 2) {
                linkerUpdateUserContent.toUserId = h.d(gVar);
            } else if (b == 3) {
                long a2 = gVar.a();
                String str = null;
                String str2 = null;
                while (true) {
                    int b2 = gVar.b();
                    if (b2 == -1) {
                        break;
                    }
                    if (b2 == 1) {
                        str = h.d(gVar);
                    } else if (b2 == 2) {
                        str2 = h.d(gVar);
                    }
                }
                gVar.a(a2);
                if (str == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (str2 == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                linkerUpdateUserContent.updateInfo.put(str, str2);
            } else if (b == 4) {
                linkerUpdateUserContent.mLinkUsers.add(n.a(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerUpdateUserContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
