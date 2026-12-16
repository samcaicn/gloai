package com.bytedance.sdk.open.aweme;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface a {

    /* renamed from: com.bytedance.sdk.open.aweme.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EnumC0095a {
        AUTO,
        DOUYIN_ONLY,
        LITE_ONLY,
        HOTSOON_ONLY,
        LITE_AND_HOTSOON,
        DOUYIN_AND_HOTSOON,
        DOUYIN_AND_LITE,
        SEARCH_ONLY,
        SELECT_ONLY,
        MAYA_ONLY;

        public static EnumC0095a valueOf(String str) {
            return (EnumC0095a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0095a.class, str), EnumC0095a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
