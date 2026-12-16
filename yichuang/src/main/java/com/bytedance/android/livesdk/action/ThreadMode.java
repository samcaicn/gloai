package com.bytedance.android.livesdk.action;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum ThreadMode {
    POSTING,
    MAIN,
    BACKGROUND,
    ASYNC;

    public static ThreadMode valueOf(String str) {
        return (ThreadMode) ZeusTransformUtils.preCheckCast(Enum.valueOf(ThreadMode.class, str), ThreadMode.class, "com.byted.broadcast.lite");
    }
}
