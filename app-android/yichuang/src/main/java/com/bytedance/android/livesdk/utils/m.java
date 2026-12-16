package com.bytedance.android.livesdk.utils;

/* compiled from: Coordtransform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m {
    private static double a = 52.35987755982988d;
    private static double b = 3.141592653589793d;
    private static double c = 6378245.0d;
    private static double d = 0.006693421622965943d;

    public static Double[] a(Double d2, Double d3) {
        if (b(d2, d3)) {
            return new Double[]{d2, d3};
        }
        double doubleValue = a(d2.doubleValue() - 105.0d, d3.doubleValue() - 35.0d).doubleValue();
        double doubleValue2 = b(d2.doubleValue() - 105.0d, d3.doubleValue() - 35.0d).doubleValue();
        double doubleValue3 = (d3.doubleValue() / 180.0d) * b;
        double sin = Math.sin(doubleValue3);
        double d4 = 1.0d - ((d * sin) * sin);
        double sqrt = Math.sqrt(d4);
        double d5 = c;
        return new Double[]{Double.valueOf(d2.doubleValue() + ((doubleValue2 * 180.0d) / (((d5 / sqrt) * Math.cos(doubleValue3)) * b))), Double.valueOf(d3.doubleValue() + ((doubleValue * 180.0d) / ((((1.0d - d) * d5) / (d4 * sqrt)) * b)))};
    }

    private static Double a(double d2, double d3) {
        double d4 = d2 * 2.0d;
        return Double.valueOf((-100.0d) + d4 + (d3 * 3.0d) + (d3 * 0.2d * d3) + (0.1d * d2 * d3) + (Math.sqrt(Math.abs(d2)) * 0.2d) + ((((Math.sin((d2 * 6.0d) * b) * 20.0d) + (Math.sin(d4 * b) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(b * d3) * 20.0d) + (Math.sin((d3 / 3.0d) * b) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d3 / 12.0d) * b) * 160.0d) + (Math.sin((d3 * b) / 30.0d) * 320.0d)) * 2.0d) / 3.0d));
    }

    private static Double b(double d2, double d3) {
        double d4 = d2 * 0.1d;
        return Double.valueOf(d2 + 300.0d + (d3 * 2.0d) + (d4 * d2) + (d4 * d3) + (Math.sqrt(Math.abs(d2)) * 0.1d) + ((((Math.sin((6.0d * d2) * b) * 20.0d) + (Math.sin((d2 * 2.0d) * b) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(b * d2) * 20.0d) + (Math.sin((d2 / 3.0d) * b) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * b) * 150.0d) + (Math.sin((d2 / 30.0d) * b) * 300.0d)) * 2.0d) / 3.0d));
    }

    private static boolean b(Double d2, Double d3) {
        return d2.doubleValue() < 72.004d || d2.doubleValue() > 137.8347d || d3.doubleValue() < 0.8293d || d3.doubleValue() > 55.8271d;
    }
}
