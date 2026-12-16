package me.ele.lancet.base;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Scope.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum b {
    SELF,
    DIRECT,
    ALL,
    LEAF,
    ALL_SELF,
    DIRECT_SELF;

    public static b valueOf(String str) {
        return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
    }
}
