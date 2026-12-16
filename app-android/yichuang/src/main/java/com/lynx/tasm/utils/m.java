package com.lynx.tasm.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Value.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class m {
    public final float a;
    public final a b;

    public m(float f2, a aVar) {
        this.a = f2;
        this.b = aVar;
    }

    /* compiled from: Value.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        PX,
        PERCENTAGE;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }
}
