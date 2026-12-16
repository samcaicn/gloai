package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _TalkRoomEmojiPermission_ProtoDecoder implements b<TalkRoomEmojiPermission> {
    public static TalkRoomEmojiPermission decodeStatic(g gVar) throws Exception {
        TalkRoomEmojiPermission talkRoomEmojiPermission = new TalkRoomEmojiPermission();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return talkRoomEmojiPermission;
            }
            if (b == 1) {
                talkRoomEmojiPermission.hasPermission = h.a(gVar);
            } else if (b == 2) {
                talkRoomEmojiPermission.toastWithoutPermission = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final TalkRoomEmojiPermission m16decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
