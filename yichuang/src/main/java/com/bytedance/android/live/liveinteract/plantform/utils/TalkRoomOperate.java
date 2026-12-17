package com.bytedance.android.live.liveinteract.plantform.utils;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LinkSlardarMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/utils/TalkRoomOperate;", "", "operate", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getOperate", "()Ljava/lang/String;", "INVITE", "PERMIT", "SILENCE", "UNSILENCE", "DISCONNECT", "liveinteract-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum TalkRoomOperate {
    INVITE("invite"),
    PERMIT("permit"),
    SILENCE("silence"),
    UNSILENCE("unsilence"),
    DISCONNECT("disconnect");

    private final String g;

    public static TalkRoomOperate valueOf(String str) {
        return (TalkRoomOperate) ZeusTransformUtils.preCheckCast(Enum.valueOf(TalkRoomOperate.class, str), TalkRoomOperate.class, "com.byted.broadcast.lite");
    }

    TalkRoomOperate(String str) {
        this.g = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getG() {
        return this.g;
    }
}
