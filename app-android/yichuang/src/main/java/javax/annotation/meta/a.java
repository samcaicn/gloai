package javax.annotation.meta;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: When.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum a {
    ALWAYS,
    UNKNOWN,
    MAYBE,
    NEVER;

    public static a valueOf(String str) {
        return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
    }
}
