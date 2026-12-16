package com.bytedance.android.livesdk.config.link;

import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MultiAnchorPkConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static boolean a() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.MULTI_ANCHOR_PK_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
