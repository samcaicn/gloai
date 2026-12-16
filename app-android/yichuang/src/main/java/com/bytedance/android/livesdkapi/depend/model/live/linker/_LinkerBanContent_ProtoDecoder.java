package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerBanContent_ProtoDecoder implements b<LinkerBanContent> {
    public static LinkerBanContent decodeStatic(g gVar) throws Exception {
        LinkerBanContent linkerBanContent = new LinkerBanContent();
        linkerBanContent.banUsers = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerBanContent;
            }
            if (b == 1) {
                linkerBanContent.banUsers.add(_BanUser_ProtoDecoder.decodeStatic(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerBanContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
