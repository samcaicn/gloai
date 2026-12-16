package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _TextFormat_ProtoDecoder implements b<TextFormat> {
    public static TextFormat decodeStatic(g gVar) throws Exception {
        TextFormat textFormat = new TextFormat();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return textFormat;
            }
            if (b == 1) {
                textFormat.color = h.d(gVar);
            } else if (b == 3) {
                textFormat.italic = h.a(gVar);
            } else if (b == 4) {
                textFormat.weight = h.b(gVar);
            } else if (b == 6) {
                textFormat.fontSize = h.b(gVar);
            } else if (b == 7) {
                textFormat.useHeighLight = h.a(gVar);
            } else if (b == 8) {
                textFormat.useRemoteColor = h.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final TextFormat decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
