package com.bytedance.android.livesdk.utils;

import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DeviceScoreHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class q {
    public static float a(boolean z) {
        if (z) {
            return ((Float) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ANCHOR_DEVICE_RECORD_SCORE.getValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
        }
        return ((Float) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_AUDIENCE_DEVICE_OVERALL_SCORE.getValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
    }
}
