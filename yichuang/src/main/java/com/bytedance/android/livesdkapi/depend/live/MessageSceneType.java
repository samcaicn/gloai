package com.bytedance.android.livesdkapi.depend.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum MessageSceneType {
    DEFAULT,
    ANCHOR_COMMENT_SECTION,
    AUDIENCE_COMMENT_SECTION,
    ANCHOR_MESSAGE_FILTER;

    public static MessageSceneType valueOf(String str) {
        return (MessageSceneType) ZeusTransformUtils.preCheckCast(Enum.valueOf(MessageSceneType.class, str), MessageSceneType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
