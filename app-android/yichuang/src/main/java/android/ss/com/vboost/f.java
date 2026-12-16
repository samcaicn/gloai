package android.ss.com.vboost;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FrequencyLevel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum f {
    LEVEL_0("level_0", 0),
    LEVEL_1("level_1", 1),
    LEVEL_2("level_2", 2),
    LEVEL_3("level_3", 3),
    LEVEL_4("level_4", 4),
    LEVEL_5("level_5", 5),
    LEVEL_6("level_6", 6),
    LEVEL_7("level_7", 7),
    LEVEL_8("level_8", 8),
    LEVEL_9("level_9", 9);

    private String k;
    private int l;

    public static f valueOf(String str) {
        return (f) ZeusTransformUtils.preCheckCast(Enum.valueOf(f.class, str), f.class, "com.byted.broadcast.lite");
    }

    f(String str, int i) {
        this.k = str;
        this.l = i;
    }

    public static f a(int i) {
        switch (i) {
            case 0:
                return LEVEL_0;
            case 1:
                return LEVEL_1;
            case 2:
                return LEVEL_2;
            case 3:
                return LEVEL_3;
            case 4:
                return LEVEL_4;
            case 5:
                return LEVEL_5;
            case 6:
                return LEVEL_6;
            case 7:
                return LEVEL_7;
            case 8:
                return LEVEL_8;
            case 9:
                return LEVEL_9;
            default:
                return null;
        }
    }
}
