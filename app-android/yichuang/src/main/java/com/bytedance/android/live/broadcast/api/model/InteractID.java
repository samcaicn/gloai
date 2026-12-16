package com.bytedance.android.live.broadcast.api.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: InteractEntranceResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/InteractID;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "Unknown", "Comment", "Lottery", "DrawSth", "KTV", "Blinked", "GiftVote", "EffectGame", "WGameX", "WMiniGame", "CloudGame", "DynamicItem", "LinkMicEmojiItem", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum InteractID {
    Unknown(0),
    Comment(1),
    Lottery(2),
    DrawSth(3),
    KTV(4),
    Blinked(5),
    GiftVote(6),
    EffectGame(7),
    WGameX(8),
    WMiniGame(9),
    CloudGame(10),
    DynamicItem(11),
    LinkMicEmojiItem(12);

    private final int o;

    public static InteractID valueOf(String str) {
        return (InteractID) ZeusTransformUtils.preCheckCast(Enum.valueOf(InteractID.class, str), InteractID.class, "com.byted.broadcast.lite");
    }

    InteractID(int i) {
        this.o = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getO() {
        return this.o;
    }
}
