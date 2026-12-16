package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _Text_ProtoDecoder implements b<Text> {
    public static Text decodeStatic(g gVar) throws Exception {
        Text text = new Text();
        text.pieces = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return text;
            }
            if (b == 1) {
                text.key = h.d(gVar);
            } else if (b == 2) {
                text.defaultPattern = h.d(gVar);
            } else if (b == 3) {
                text.defaultFormat = _TextFormat_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 4) {
                text.pieces.add(_TextPiece_ProtoDecoder.decodeStatic(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final Text decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
