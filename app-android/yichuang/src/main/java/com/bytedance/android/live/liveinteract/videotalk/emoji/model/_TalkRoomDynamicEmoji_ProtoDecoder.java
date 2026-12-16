package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _TalkRoomDynamicEmoji_ProtoDecoder implements b<TalkRoomDynamicEmoji> {
    public static TalkRoomDynamicEmoji decodeStatic(g gVar) throws Exception {
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = new TalkRoomDynamicEmoji();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        talkRoomDynamicEmoji.emojiId = h.c(gVar);
                        break;
                    case 2:
                        talkRoomDynamicEmoji.isRandomEmoji = h.a(gVar);
                        break;
                    case 3:
                        talkRoomDynamicEmoji.emojiImage = m.a(gVar);
                        break;
                    case 4:
                        talkRoomDynamicEmoji.emojiDynamicImage = m.a(gVar);
                        break;
                    case 5:
                        talkRoomDynamicEmoji.emojiName = h.d(gVar);
                        break;
                    case 6:
                        talkRoomDynamicEmoji.animationDuration = h.c(gVar);
                        break;
                    case 7:
                        talkRoomDynamicEmoji.emojiResultShowDuration = h.c(gVar);
                        break;
                    case 8:
                        talkRoomDynamicEmoji.emojiType = h.b(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        talkRoomDynamicEmoji.emojiPermission = _TalkRoomEmojiPermission_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        talkRoomDynamicEmoji.emojiSoundUrl = h.d(gVar);
                        break;
                    case 11:
                        talkRoomDynamicEmoji.interactEmoji = _TalkRoomInteractEmoji_ProtoDecoder.decodeStatic(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return talkRoomDynamicEmoji;
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final TalkRoomDynamicEmoji m15decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
