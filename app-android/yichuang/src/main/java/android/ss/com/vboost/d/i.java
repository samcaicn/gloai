package android.ss.com.vboost.d;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UpdateStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
enum i {
    FIFO(0),
    LIFO(1),
    SMALL(2),
    LAGER(3);

    public static i valueOf(String str) {
        return (i) ZeusTransformUtils.preCheckCast(Enum.valueOf(i.class, str), i.class, "com.byted.broadcast.lite");
    }

    i(int i) {
    }
}
