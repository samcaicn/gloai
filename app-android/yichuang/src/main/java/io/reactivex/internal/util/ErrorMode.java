package io.reactivex.internal.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum ErrorMode {
    IMMEDIATE,
    BOUNDARY,
    END;

    public static ErrorMode valueOf(String str) {
        return (ErrorMode) ZeusTransformUtils.preCheckCast(Enum.valueOf(ErrorMode.class, str), ErrorMode.class, "com.byted.broadcast.lite");
    }
}
