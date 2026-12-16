package com.lynx.tasm.ui.image;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImageResizeMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum g {
    AUTO,
    RESIZE,
    SCALE;

    public static g valueOf(String str) {
        return (g) ZeusTransformUtils.preCheckCast(Enum.valueOf(g.class, str), g.class, "com.byted.broadcast.lite");
    }
}
