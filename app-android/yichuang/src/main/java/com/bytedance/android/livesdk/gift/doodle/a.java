package com.bytedance.android.livesdk.gift.doodle;

import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DoodleConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static boolean a() {
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_DOODLE_TEMPLATE_ENABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2;
    }
}
