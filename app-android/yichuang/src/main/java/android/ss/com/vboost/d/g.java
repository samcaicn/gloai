package android.ss.com.vboost.d;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TimeoutStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum g {
    USE_PROVIDERS(0),
    USE_OURS(1),
    USER_CANCEL(2),
    ONE_TIME(3),
    ETERNAL(4);

    public static g valueOf(String str) {
        return (g) ZeusTransformUtils.preCheckCast(Enum.valueOf(g.class, str), g.class, "com.byted.broadcast.lite");
    }

    g(int i) {
    }
}
