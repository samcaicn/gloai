package com.bytedance.android.live.textmessage.api;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ITextMessageService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/textmessage/api/TextWidgetType;", "", "(Ljava/lang/String;I)V", "WIDGET_TYPE_NORMAL", "WIDGET_TYPE_HIBOARD", "WIDGET_TYPE_FLOAT", "WIDGET_TYPE_BC_MINI", "WIDGET_TYPE_BC", "livetextmessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.api.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum TextWidgetType {
    WIDGET_TYPE_NORMAL,
    WIDGET_TYPE_HIBOARD,
    WIDGET_TYPE_FLOAT,
    WIDGET_TYPE_BC_MINI,
    WIDGET_TYPE_BC;

    public static TextWidgetType valueOf(String str) {
        return (TextWidgetType) ZeusTransformUtils.preCheckCast(Enum.valueOf(TextWidgetType.class, str), TextWidgetType.class, "com.byted.broadcast.lite");
    }
}
