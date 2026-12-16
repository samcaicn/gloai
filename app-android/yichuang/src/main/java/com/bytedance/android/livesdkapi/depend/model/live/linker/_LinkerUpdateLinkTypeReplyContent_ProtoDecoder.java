package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerUpdateLinkTypeReplyContent_ProtoDecoder implements b<LinkerUpdateLinkTypeReplyContent> {
    public static LinkerUpdateLinkTypeReplyContent decodeStatic(g gVar) throws Exception {
        LinkerUpdateLinkTypeReplyContent linkerUpdateLinkTypeReplyContent = new LinkerUpdateLinkTypeReplyContent();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerUpdateLinkTypeReplyContent;
            }
            if (b == 1) {
                linkerUpdateLinkTypeReplyContent.fromOpenId = h.d(gVar);
            } else if (b == 2) {
                linkerUpdateLinkTypeReplyContent.toOpenId = h.d(gVar);
            } else if (b == 3) {
                linkerUpdateLinkTypeReplyContent.replyType = h.b(gVar);
            } else if (b == 4) {
                linkerUpdateLinkTypeReplyContent.prompts = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerUpdateLinkTypeReplyContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
