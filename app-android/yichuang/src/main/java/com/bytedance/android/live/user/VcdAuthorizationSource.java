package com.bytedance.android.live.user;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IUserService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/user/VcdAuthorizationSource;", "", "source", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getSource", "()Ljava/lang/String;", "ROOM_CREATE", "LUCKY_BOX_SEND", "LUCKY_BOX_RUSH", "LINK_IN_ROOM", "LOTTERY_CREATE", "LOTTERY_PARTICIPATE", "account-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.user.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum VcdAuthorizationSource {
    ROOM_CREATE("room_create"),
    LUCKY_BOX_SEND("lucky_box_send"),
    LUCKY_BOX_RUSH("lucky_box_rush"),
    LINK_IN_ROOM("linkmic_audience"),
    LOTTERY_CREATE("lottery_create"),
    LOTTERY_PARTICIPATE("lottery_participate");

    private final String h;

    public static VcdAuthorizationSource valueOf(String str) {
        return (VcdAuthorizationSource) ZeusTransformUtils.preCheckCast(Enum.valueOf(VcdAuthorizationSource.class, str), VcdAuthorizationSource.class, "com.byted.broadcast.lite");
    }

    VcdAuthorizationSource(String str) {
        this.h = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getH() {
        return this.h;
    }
}
