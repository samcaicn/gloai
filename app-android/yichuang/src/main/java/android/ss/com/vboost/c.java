package android.ss.com.vboost;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CoreCluster.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum c {
    SILVER(1),
    GOLD(2),
    SUPER(3);

    private int d;

    public static c valueOf(String str) {
        return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
    }

    c(int i) {
        this.d = i;
    }

    public int a() {
        return this.d;
    }

    public static c a(int i) {
        if (i == 1) {
            return SILVER;
        }
        if (i == 2) {
            return GOLD;
        }
        if (i != 3) {
            return null;
        }
        return SUPER;
    }
}
