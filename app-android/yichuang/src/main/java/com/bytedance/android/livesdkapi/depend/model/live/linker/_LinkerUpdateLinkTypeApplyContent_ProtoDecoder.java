package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerUpdateLinkTypeApplyContent_ProtoDecoder implements b<LinkerUpdateLinkTypeApplyContent> {
    public static LinkerUpdateLinkTypeApplyContent decodeStatic(g gVar) throws Exception {
        LinkerUpdateLinkTypeApplyContent linkerUpdateLinkTypeApplyContent = new LinkerUpdateLinkTypeApplyContent();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerUpdateLinkTypeApplyContent;
            }
            if (b == 1) {
                linkerUpdateLinkTypeApplyContent.fromOpenId = h.d(gVar);
            } else if (b == 2) {
                linkerUpdateLinkTypeApplyContent.toOpenId = h.d(gVar);
            } else if (b == 3) {
                linkerUpdateLinkTypeApplyContent.linkType = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerUpdateLinkTypeApplyContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
