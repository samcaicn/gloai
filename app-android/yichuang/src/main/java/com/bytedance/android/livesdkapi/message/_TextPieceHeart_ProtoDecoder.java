package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TextPieceHeart_ProtoDecoder implements b<TextPieceHeart> {
    public static TextPieceHeart decodeStatic(g gVar) throws Exception {
        TextPieceHeart textPieceHeart = new TextPieceHeart();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return textPieceHeart;
            }
            if (b == 1) {
                textPieceHeart.color = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TextPieceHeart decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
