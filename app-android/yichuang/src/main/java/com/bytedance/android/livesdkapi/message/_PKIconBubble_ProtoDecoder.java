package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _PKIconBubble_ProtoDecoder implements b<PKIconBubble> {
    public static PKIconBubble decodeStatic(g gVar) throws Exception {
        PKIconBubble pKIconBubble = new PKIconBubble();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return pKIconBubble;
            }
            if (b == 1) {
                pKIconBubble.displayIcon = m.a(gVar);
            } else if (b == 2) {
                pKIconBubble.displayTest = _Text_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 3) {
                pKIconBubble.schema = h.d(gVar);
            } else if (b == 4) {
                pKIconBubble.bubbleType = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final PKIconBubble decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
