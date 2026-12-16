package com.bytedance.android.live.textmessage.messagefilter.widget;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: AbsTextWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/textmessage/messagefilter/widget/ScrollType;", "", "(Ljava/lang/String;I)V", "NO_SCROLL", "UP", "DOWN", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.messagefilter.widget.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum ScrollType {
    NO_SCROLL,
    UP,
    DOWN;

    public static ScrollType valueOf(String str) {
        return (ScrollType) ZeusTransformUtils.preCheckCast(Enum.valueOf(ScrollType.class, str), ScrollType.class, "com.byted.broadcast.lite");
    }
}
