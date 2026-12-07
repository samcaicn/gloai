package com.yunke.base.probe;
public final class c {
    public static final com.yunke.base.probe.c a;

    static c()
    {
        com.yunke.base.probe.c.a = new com.yunke.base.probe.c();
        return;
    }

    private c()
    {
        return;
    }

    public final long a(byte[] p23, int p24, int p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "luma");
        if ((p24 >= 2) && ((p25 >= 2) && (p23.length >= (p24 * p25)))) {
            int[] v5_1 = new int[72];
            int v7_0 = 0;
            while (v7_0 < 8) {
                int v9_1 = ((v7_0 * p25) / 8);
                int v11 = (v7_0 + 1);
                int v8_1 = Math.max((v9_1 + 1), ((v11 * p25) / 8));
                int v10_1 = 0;
                while (v10_1 < 9) {
                    int v13_1 = ((v10_1 * p24) / 9);
                    int v15 = (v10_1 + 1);
                    int v12_4 = Math.max((v13_1 + 1), ((v15 * p24) / 9));
                    int v14_1 = v9_1;
                    long v16_1 = 0;
                    while (v14_1 < v8_1) {
                        int v3_7 = v13_1;
                        while (v3_7 < v12_4) {
                            v16_1 += ((long) (p23[((v14_1 * p24) + v3_7)] & 255));
                            v3_7++;
                        }
                        v14_1++;
                    }
                    int v21_0 = v7_0;
                    v5_1[((v21_0 * 9) + v10_1)] = ((int) (v16_1 / ((long) ((v8_1 - v9_1) * (v12_4 - v13_1)))));
                    v10_1 = v15;
                    v7_0 = v21_0;
                }
                v7_0 = v11;
            }
            int v3_0 = 0;
            int v0_1 = 0;
            int v1_1 = 0;
            while (v0_1 < 8) {
                int v2_1 = 0;
                while (v2_1 < 8) {
                    long v6_1 = ((v0_1 * 9) + v2_1);
                    if (v5_1[v6_1] > v5_1[(v6_1 + 1)]) {
                        v3_0 |= (1 << v1_1);
                    }
                    v1_1++;
                    v2_1++;
                }
                v0_1++;
            }
            return v3_0;
        } else {
            return 0;
        }
    }

    public final String b(long p1)
    {
        String v0_0 = Long.toHexString(p1);
        String v1_3 = kotlin.text.t.x("0", (16 - v0_0.length()));
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append(v1_3);
        v2_2.append(v0_0);
        return v2_2.toString();
    }
}
