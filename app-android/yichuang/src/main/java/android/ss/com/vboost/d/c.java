package android.ss.com.vboost.d;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: NotifyStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
enum c {
    DIRECT(0),
    ASYNC(1);

    public static c valueOf(String str) {
        return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
    }

    c(int i) {
    }
}
