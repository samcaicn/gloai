package com.bytedance.android.livehostapi.business.depend.share;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum ShareScene {
    DETAIL,
    PROFILE,
    LIVE,
    MOMENT,
    OTHERS,
    H5,
    PRE_LIVE;

    public static ShareScene valueOf(String str) {
        return (ShareScene) ZeusTransformUtils.preCheckCast(Enum.valueOf(ShareScene.class, str), ShareScene.class, "com.byted.broadcast.lite");
    }
}
