package jxl.read.biff;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class RKHelper {
    private RKHelper() {
    }

    public static double getDouble(int i2) {
        if ((i2 & 2) != 0) {
            double d = i2 >> 2;
            return (i2 & 1) != 0 ? d / 100.0d : d;
        }
        double longBitsToDouble = Double.longBitsToDouble((i2 & (-4)) << 32);
        return (i2 & 1) != 0 ? longBitsToDouble / 100.0d : longBitsToDouble;
    }
}
