package com.bytedance.android.livesdk.rank.constant;

import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RankType.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static boolean a() {
        int b = b();
        return (b == 12 || b == 16 || b == 31) ? false : true;
    }

    public static int b() {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DEFAULT_RANK_TYPE.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (num.intValue() > 0) {
            return num.intValue();
        }
        return 12;
    }
}
