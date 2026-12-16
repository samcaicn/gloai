package com.ss.android.videoshop.log.tracer;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum PathID {
    PLAY,
    SEEK,
    ENTER_FULLSCREEN,
    EXIT_FULLSCREEN,
    TEXTURE_SIZE,
    KEEP_SCREEN;

    public static PathID valueOf(String str) {
        return (PathID) ZeusTransformUtils.preCheckCast(Enum.valueOf(PathID.class, str), PathID.class, "com.byted.broadcast.lite");
    }
}
