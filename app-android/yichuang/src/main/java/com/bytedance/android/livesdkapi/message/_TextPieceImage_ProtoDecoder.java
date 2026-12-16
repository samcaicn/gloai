package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TextPieceImage_ProtoDecoder implements b<TextPieceImage> {
    public static TextPieceImage decodeStatic(g gVar) throws Exception {
        TextPieceImage textPieceImage = new TextPieceImage();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return textPieceImage;
            }
            if (b == 1) {
                textPieceImage.imageModel = m.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TextPieceImage decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
