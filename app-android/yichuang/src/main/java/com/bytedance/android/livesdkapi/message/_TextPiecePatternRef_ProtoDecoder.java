package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TextPiecePatternRef_ProtoDecoder implements b<TextPiecePatternRef> {
    public static TextPiecePatternRef decodeStatic(g gVar) throws Exception {
        TextPiecePatternRef textPiecePatternRef = new TextPiecePatternRef();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return textPiecePatternRef;
            }
            if (b == 1) {
                textPiecePatternRef.key = h.d(gVar);
            } else if (b == 2) {
                textPiecePatternRef.defaultPattern = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TextPiecePatternRef decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
