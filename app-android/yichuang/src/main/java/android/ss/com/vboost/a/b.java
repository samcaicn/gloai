package android.ss.com.vboost.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CoreLimitBy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum b {
    USER_SPECIFIED(1),
    BIND_CLUSTER(2);

    public static b valueOf(String str) {
        return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
    }

    b(int i) {
    }
}
