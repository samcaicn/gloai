package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.user.x;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TextPieceUser_ProtoDecoder implements b<TextPieceUser> {
    public static TextPieceUser decodeStatic(g gVar) throws Exception {
        TextPieceUser textPieceUser = new TextPieceUser();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return textPieceUser;
            }
            if (b == 1) {
                textPieceUser.user = x.a(gVar);
            } else if (b == 2) {
                textPieceUser.withColon = h.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TextPieceUser decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
