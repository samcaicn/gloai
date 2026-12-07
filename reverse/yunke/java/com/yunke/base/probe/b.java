package com.yunke.base.probe;
public final class b {
    public static final com.yunke.base.probe.b a;

    static b()
    {
        com.yunke.base.probe.b.a = new com.yunke.base.probe.b();
        return;
    }

    private b()
    {
        return;
    }

    public final com.yunke.base.probe.a a(android.graphics.Bitmap p31)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "bitmap");
        int v5 = p31.getWidth();
        int v9 = p31.getHeight();
        int v1_25 = 0;
        try {
            if ((v5 > 0) && (v9 > 0)) {
                if ((((long) v5) * ((long) v9)) <= 1000000000) {
                    int v3_7 = new int[(v5 * v9)];
                    p31.getPixels(v3_7, 0, v5, 0, 0, v5, v9);
                    int v1_22 = this.c(v5, v9, 512);
                    int v11 = ((Number) v1_22.component1()).intValue();
                    int v12 = ((Number) v1_22.component2()).intValue();
                    v1_25 = (v11 * v12);
                    byte[] v13 = new byte[v1_25];
                    long v2_8 = 0;
                    while (v2_8 < v12) {
                        int v6_6 = ((v2_8 * v9) / v12);
                        int v8_1 = (v2_8 + 1);
                        int v7_2 = Math.max((v6_6 + 1), ((v8_1 * v9) / v12));
                        long v2_7 = (v2_8 * v11);
                        int v10_2 = 0;
                        while (v10_2 < v11) {
                            int v14_1 = ((v10_2 * v5) / v11);
                            long v16_2 = (v10_2 + 1);
                            int v1_10 = Math.max((v14_1 + 1), ((v16_2 * v5) / v11));
                            int v4_0 = v6_6;
                            int v15_1 = 0;
                            while (v4_0 < v7_2) {
                                long v19_2 = v2_7;
                                long v2_12 = v14_1;
                                while (v2_12 < v1_10) {
                                    int v21_3 = v1_10;
                                    int v1_15 = v3_7[((v4_0 * v5) + v2_12)];
                                    int v20_1 = v2_12;
                                    int v22_1 = v3_7;
                                    v15_1 += kotlin.ranges.a.l(((((((((v1_15 >> 16) & 255) * 66) + (((v1_15 >> 8) & 255) * 129)) + ((v1_15 & 255) * 25)) + 128) >> 8) + 16), 0, 255);
                                    v2_12 = (v20_1 + 1);
                                    v1_10 = v21_3;
                                    v3_7 = v22_1;
                                }
                                int v22 = v3_7;
                                v4_0++;
                                v2_7 = v19_2;
                            }
                            long v19_1 = v2_7;
                            int v22_0 = v3_7;
                            v13[(v19_1 + v10_2)] = ((byte) kotlin.ranges.a.l((v15_1 / ((v7_2 - v6_6) * (v1_10 - v14_1))), 0, 255));
                            v10_2 = v16_2;
                            v2_7 = v19_1;
                            v3_7 = v22_0;
                        }
                        v2_8 = v8_1;
                    }
                    int v22_2 = v3_7;
                    int[] v0_13 = this.c(v5, v9, 256);
                    int v14_2 = ((Number) v0_13.component1()).intValue();
                    int v15_3 = ((Number) v0_13.component2()).intValue();
                    int[] v0_8 = new int[(v14_2 * v15_3)];
                    long v2_21 = 0;
                    while (v2_21 < v15_3) {
                        int v1_2 = ((v2_21 * v9) / v15_3);
                        int v4_3 = (v2_21 + 1);
                        int v3_2 = Math.max((v1_2 + 1), ((v4_3 * v9) / v15_3));
                        long v2_4 = (v2_21 * v14_2);
                        int v6_3 = 0;
                        while (v6_3 < v14_2) {
                            int v7_5 = ((v6_3 * v5) / v14_2);
                            int v10_5 = (v6_3 + 1);
                            int[] v18_2 = v0_8;
                            int[] v0_12 = Math.max((v7_5 + 1), ((v10_5 * v5) / v14_2));
                            long v19_0 = 0;
                            int v8_0 = v1_2;
                            long v23_0 = 0;
                            long v25 = 0;
                            while (v8_0 < v3_2) {
                                int v1_3 = v7_5;
                                while (v1_3 < v0_12) {
                                    int[] v0_9 = v22_2[((v8_0 * v5) + v1_3)];
                                    v19_0 += ((long) ((v0_9 >> 16) & 255));
                                    v23_0 += ((long) ((v0_9 >> 8) & 255));
                                    v25 += ((long) (v0_9 & 255));
                                    v1_3++;
                                }
                                long v28 = v2_4;
                                v8_0++;
                            }
                            int v30_2 = v1_2;
                            long v28_1 = v2_4;
                            int v29_1 = v3_2;
                            int[] v0_19 = ((long) ((v29_1 - v30_2) * (v0_12 - v7_5)));
                            long v16_0 = v0_19;
                            v18_2[(v28_1 + v6_3)] = (kotlin.ranges.a.l(((int) (v25 / v16_0)), 0, 255) | (((kotlin.ranges.a.l(((int) (v19_0 / v0_19)), 0, 255) << 16) | -16777216) | (kotlin.ranges.a.l(((int) (v23_0 / v16_0)), 0, 255) << 8)));
                            v1_2 = v30_2;
                            v6_3 = v10_5;
                            v0_8 = v18_2;
                            v2_4 = v28_1;
                            v3_2 = v29_1;
                        }
                        v2_21 = v4_3;
                    }
                    return new com.yunke.base.probe.a(v11, v12, v13, v14_2, v15_3, v0_8);
                } else {
                    return 0;
                }
            } else {
                return v1_25;
            }
        } catch (Throwable) {
            return v1_25;
        }
    }

    public final com.yunke.base.probe.a b(byte[] p27, int p28, int p29, boolean p30)
    {
        int v3_1 = p29;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "data");
        if ((p28 > 0) && (p29 > 0)) {
            int v5 = (p28 * p29);
            if (p27.length >= ((v5 / 2) + v5)) {
                byte[] v4_3 = this.c(p28, p29, 512);
                int v8 = ((Number) v4_3.component1()).intValue();
                int v9 = ((Number) v4_3.component2()).intValue();
                byte[] v10 = new byte[(v8 * v9)];
                int v6_2 = 0;
                while (v6_2 < v9) {
                    int v11_1 = ((v6_2 * p29) / v9);
                    int[] v13_0 = (v6_2 + 1);
                    int v12_1 = Math.max((v11_1 + 1), ((v13_0 * p29) / v9));
                    int v6_1 = (v6_2 * v8);
                    byte[] v14_2 = 0;
                    while (v14_2 < v8) {
                        int v15_5 = ((v14_2 * p28) / v8);
                        byte[] v16_0 = (v14_2 + 1);
                        byte[] v4_2 = Math.max((v15_5 + 1), ((v16_0 * p28) / v8));
                        byte[] v1_6 = v11_1;
                        int v7_3 = 0;
                        while (v1_6 < v12_1) {
                            byte[] v1_11 = v15_5;
                            while (v1_11 < v4_2) {
                                v7_3 += (p27[((v1_6 * p28) + v1_11)] & 255);
                                v1_11++;
                            }
                            v1_6++;
                        }
                        v10[(v14_2 + v6_1)] = ((byte) kotlin.ranges.a.l((v7_3 / ((v12_1 - v11_1) * (v4_2 - v15_5))), 0, 255));
                        v14_2 = v16_0;
                    }
                    v6_2 = v13_0;
                }
                byte[] v1_15 = this.c(p28, p29, 256);
                int v11_2 = ((Number) v1_15.component1()).intValue();
                int v12_2 = ((Number) v1_15.component2()).intValue();
                int[] v13_1 = new int[(v11_2 * v12_2)];
                byte[] v1_19 = (p30 ^ 1);
                byte[] v4_13 = 0;
                while (v4_13 < v12_2) {
                    int v6_6 = ((v4_13 * v3_1) / v12_2);
                    byte[] v14_4 = (v4_13 + 1);
                    int v7_9 = Math.max((v6_6 + 1), ((v14_4 * v3_1) / v12_2));
                    byte[] v16_1 = v1_19;
                    byte[] v1_2 = (((kotlin.ranges.a.l(((v6_6 + v7_9) / 2), 0, (v3_1 - 1)) / 2) * p28) + v5);
                    byte[] v4_15 = (v4_13 * v11_2);
                    int v2_7 = 0;
                    while (v2_7 < v11_2) {
                        int v15_11 = ((v2_7 * p28) / v11_2);
                        byte[] v17_2 = v1_2;
                        int v19_1 = (v2_7 + 1);
                        byte[] v21_1 = v2_7;
                        byte[] v1_5 = Math.max((v15_11 + 1), ((v19_1 * p28) / v11_2));
                        int v2_9 = v6_6;
                        int v20_0 = 0;
                        while (v2_9 < v7_9) {
                            int v2_8 = v15_11;
                            while (v2_8 < v1_5) {
                                v20_0 += (p27[((v2_9 * p28) + v2_8)] & 255);
                                v2_8++;
                            }
                            v2_9++;
                        }
                        byte[] v25_1 = v1_5;
                        byte[] v1_27 = (v20_0 / ((v7_9 - v6_6) * (v25_1 - v15_11)));
                        int v2_2 = (v17_2 + (kotlin.ranges.a.l(((v15_11 + v25_1) / 2), 0, (p28 - 2)) & 32766));
                        v13_1[(v4_15 + v21_1)] = this.d(v1_27, ((p27[(v2_2 + p30)] & 255) - 128), ((p27[(v2_2 + v16_1)] & 255) - 128));
                        v1_2 = v17_2;
                        v2_7 = v19_1;
                    }
                    v3_1 = p29;
                    v4_13 = v14_4;
                    v1_19 = v16_1;
                }
                return new com.yunke.base.probe.a(v8, v9, v10, v11_2, v12_2, v13_1);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final kotlin.Pair c(int p6, int p7, int p8)
    {
        int v0_0 = Integer.valueOf(2);
        if ((p6 > null) && (p7 > 0)) {
            int v0_1 = Math.max(p6, p7);
            if (v0_1 > p8) {
                double v1_0 = (((double) p8) / ((double) v0_1));
                return kotlin.f.a(Integer.valueOf(kotlin.ranges.a.d(k4.b.a((((double) p6) * v1_0)), 2)), Integer.valueOf(kotlin.ranges.a.d(k4.b.a((((double) p7) * v1_0)), 2)));
            } else {
                return kotlin.f.a(Integer.valueOf(p6), Integer.valueOf(p7));
            }
        } else {
            return kotlin.f.a(v0_0, v0_0);
        }
    }

    public final int d(int p4, int p5, int p6)
    {
        int v4_9 = (kotlin.ranges.a.d((p4 - 16), 0) * 298);
        return (kotlin.ranges.a.l((((v4_9 + (p5 * 516)) + 128) >> 8), 0, 255) | ((-16777216 | (kotlin.ranges.a.l(((((p6 * 409) + v4_9) + 128) >> 8), 0, 255) << 16)) | (kotlin.ranges.a.l(((((v4_9 - (p5 * 100)) - (p6 * 208)) + 128) >> 8), 0, 255) << 8)));
    }
}
