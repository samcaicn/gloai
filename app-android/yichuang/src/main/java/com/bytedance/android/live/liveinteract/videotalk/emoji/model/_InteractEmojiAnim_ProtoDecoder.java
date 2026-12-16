package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _InteractEmojiAnim_ProtoDecoder implements b<InteractEmojiAnim> {
    public static InteractEmojiAnim decodeStatic(g gVar) throws Exception {
        InteractEmojiAnim interactEmojiAnim = new InteractEmojiAnim();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return interactEmojiAnim;
            }
            if (b == 1) {
                interactEmojiAnim.dynamicImage = m.a(gVar);
            } else if (b == 2) {
                interactEmojiAnim.duration = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final InteractEmojiAnim m14decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
