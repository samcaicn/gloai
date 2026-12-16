package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model._TalkRoomDynamicEmoji_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _LinkMicDynamicEmojiMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gs implements com.bytedance.android.tools.pbadapter.a.b<by> {
    public static by a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        by byVar = new by();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return byVar;
            }
            if (b == 1) {
                byVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                byVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 3) {
                byVar.c = _TalkRoomDynamicEmoji_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 4) {
                byVar.d = com.bytedance.android.live.base.model.m.a(gVar);
            } else if (b == 5) {
                byVar.b = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final by decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
