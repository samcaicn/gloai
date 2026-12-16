package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TextPieceGift_ProtoDecoder implements b<TextPieceGift> {
    public static TextPieceGift decodeStatic(g gVar) throws Exception {
        TextPieceGift textPieceGift = new TextPieceGift();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return textPieceGift;
            }
            if (b == 1) {
                textPieceGift.giftId = h.c(gVar);
            } else if (b == 2) {
                textPieceGift.nameRef = _PatternRef_ProtoDecoder.decodeStatic(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TextPieceGift decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
