package com.bytedance.android.livesdk.gift.platform.business;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IGiftPlugin.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/GiftPluginType;", "", "(Ljava/lang/String;I)V", "TYPE_BANNER", "TYPE_RED_PACKET", "TYPE_GIFT_RELAY", "TYPE_PROP_POPULAR_CARD", "TYPE_GIFT_DOODLE", "TYPE_GAME_GIFT", "TYPE_PORTAL_GIFT", "TYPE_BLIND_BOX", "TYPE_LYNX_BANNER", "TYPE_FAST_GIFT", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum GiftPluginType {
    TYPE_BANNER,
    TYPE_RED_PACKET,
    TYPE_GIFT_RELAY,
    TYPE_PROP_POPULAR_CARD,
    TYPE_GIFT_DOODLE,
    TYPE_GAME_GIFT,
    TYPE_PORTAL_GIFT,
    TYPE_BLIND_BOX,
    TYPE_LYNX_BANNER,
    TYPE_FAST_GIFT;

    public static GiftPluginType valueOf(String str) {
        return (GiftPluginType) ZeusTransformUtils.preCheckCast(Enum.valueOf(GiftPluginType.class, str), GiftPluginType.class, "com.byted.broadcast.lite");
    }
}
