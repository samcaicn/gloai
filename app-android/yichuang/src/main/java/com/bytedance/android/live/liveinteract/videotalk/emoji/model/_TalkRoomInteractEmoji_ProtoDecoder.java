package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _TalkRoomInteractEmoji_ProtoDecoder implements b<TalkRoomInteractEmoji> {
    public static TalkRoomInteractEmoji decodeStatic(g gVar) throws Exception {
        TalkRoomInteractEmoji talkRoomInteractEmoji = new TalkRoomInteractEmoji();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return talkRoomInteractEmoji;
            }
            if (b == 1) {
                talkRoomInteractEmoji.senderEmoji = _InteractEmojiAnim_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                talkRoomInteractEmoji.pathEmoji = _InteractEmojiAnim_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 3) {
                talkRoomInteractEmoji.receiverEmoji = _InteractEmojiAnim_ProtoDecoder.decodeStatic(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final TalkRoomInteractEmoji m17decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
