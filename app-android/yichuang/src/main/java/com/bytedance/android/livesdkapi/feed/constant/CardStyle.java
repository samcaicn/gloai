package com.bytedance.android.livesdkapi.feed.constant;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: OpenFeedConstant.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/constant/CardStyle;", "", "(Ljava/lang/String;I)V", "SMALL_CARD_D", "SMALL_CARD_X", "PREVIEW_CARD_H", "PREVIEW_CARD_X", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum CardStyle {
    SMALL_CARD_D,
    SMALL_CARD_X,
    PREVIEW_CARD_H,
    PREVIEW_CARD_X;

    public static CardStyle valueOf(String str) {
        return (CardStyle) ZeusTransformUtils.preCheckCast(Enum.valueOf(CardStyle.class, str), CardStyle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
