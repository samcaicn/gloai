package com.yunke.base.probe;
public final class f {
    public static final com.yunke.base.probe.f a;

    static f()
    {
        com.yunke.base.probe.f.a = new com.yunke.base.probe.f();
        return;
    }

    private f()
    {
        return;
    }

    public final int a(int p1, int p2)
    {
        return (((p1 * p2) * 3) / 2);
    }

    public final boolean b(byte[] p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        if ((p3 <= 0) || ((p4 <= 0) || (p2.length < this.a(p3, p4)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final android.graphics.Bitmap c(byte[] p21, int p22, int p23, int p24, boolean p25)
    {
        int v1_0 = p22;
        int v2_1 = p23;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "data");
        if (this.b(p21, p22, p23)) {
            int v3_1;
            if (p24 <= 0) {
                v3_1 = kotlin.f.a(Integer.valueOf(p22), Integer.valueOf(p23));
            } else {
                v3_1 = com.yunke.base.probe.b.a.c(p22, p23, p24);
            }
            int v4_4 = ((Number) v3_1.component1()).intValue();
            int v3_4 = ((Number) v3_1.component2()).intValue();
            int v5_3 = (p22 * p23);
            int v6 = (p25 ^ 1);
            int[] v7_1 = new int[(v4_4 * v3_4)];
            int v8_4 = 0;
            int v9_0 = 0;
            while (v9_0 < v3_4) {
                int v10_1 = ((v9_0 * v2_1) / v3_4);
                int v12 = (v9_0 + 1);
                int v11_1 = Math.max((v10_1 + 1), ((v12 * v2_1) / v3_4));
                int v13_7 = (((kotlin.ranges.a.l(((v10_1 + v11_1) / 2), v8_4, (v2_1 - 1)) / 2) * v1_0) + v5_3);
                int v9_1 = (v9_0 * v4_4);
                int v14_1 = v8_4;
                while (v14_1 < v4_4) {
                    int v15_6 = ((v14_1 * v1_0) / v4_4);
                    int v16 = (v14_1 + 1);
                    byte[] v0_11 = Math.max((v15_6 + 1), ((v16 * v1_0) / v4_4));
                    int v1_4 = v10_1;
                    int v8_5 = 0;
                    while (v1_4 < v11_1) {
                        int v2_0 = v15_6;
                        while (v2_0 < v0_11) {
                            v8_5 += (p21[((v1_4 * p22) + v2_0)] & 255);
                            v2_0++;
                        }
                        v1_4++;
                    }
                    byte[] v19_1 = v0_11;
                    int v8_7 = (v8_5 / ((v11_1 - v10_1) * (v19_1 - v15_6)));
                    byte[] v0_21 = ((kotlin.ranges.a.l(((v15_6 + v19_1) / 2), 0, (p22 - 2)) & 32766) + v13_7);
                    int v1_11 = ((p21[(v0_21 + p25)] & 255) - 128);
                    byte[] v0_25 = ((p21[(v0_21 + v6)] & 255) - 128);
                    int v8_0 = (kotlin.ranges.a.d((v8_7 - 16), 0) * 298);
                    int v20_1 = v5_3;
                    v7_1[(v14_1 + v9_1)] = (((kotlin.ranges.a.l(((((v8_0 - (v1_11 * 100)) - (v0_25 * 208)) + 128) >> 8), 0, 255) << 8) | (-16777216 | (kotlin.ranges.a.l(((((v0_25 * 409) + v8_0) + 128) >> 8), 0, 255) << 16))) | kotlin.ranges.a.l((((v8_0 + (v1_11 * 516)) + 128) >> 8), 0, 255));
                    v5_3 = v20_1;
                    v1_0 = p22;
                    v8_4 = 0;
                    v14_1 = v16;
                }
                v1_0 = p22;
                v2_1 = p23;
                v9_0 = v12;
            }
            return android.graphics.Bitmap.createBitmap(v7_1, v4_4, v3_4, android.graphics.Bitmap$Config.ARGB_8888);
        } else {
            return 0;
        }
    }
}
