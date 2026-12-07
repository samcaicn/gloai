package com.yunke.base.probe;
public final class d {
    public static final com.yunke.base.probe.d a;

    static d()
    {
        com.yunke.base.probe.d.a = new com.yunke.base.probe.d();
        return;
    }

    private d()
    {
        return;
    }

    public final com.yunke.base.probe.e a(com.yunke.base.probe.a p68)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p68, "raster");
        int v1_1 = p68.d();
        int v3_12 = p68.b();
        double v4_13 = p68.c();
        int v5_0 = (v1_1 * v3_12);
        if (v5_0 > 0) {
            double v7_5 = new int[256];
            int v11_0 = 0;
            int v12_0 = 0;
            long v14_1 = 0;
            while(true) {
                double v8_3 = 255;
                if (v11_0 >= v5_0) {
                    break;
                }
                double v8_9 = (255 & v4_13[v11_0]);
                v7_5[v8_9] = (v7_5[v8_9] + 1);
                v12_0 += ((long) v8_9);
                v14_1 += ((long) (v8_9 * v8_9));
                v11_0++;
            }
            double v7_11;
            double v41_0;
            double v6_18;
            long v45_2;
            double v39_1;
            long v43_1;
            int v15_0;
            int v12_1 = ((double) v5_0);
            double v20 = (((double) v12_0) / v12_1);
            int v10_15 = kotlin.ranges.a.b(((((double) v14_1) / v12_1) - (v20 * v20)), 0);
            double v22 = Math.sqrt(v10_15);
            int v24 = this.f(v7_5, v5_0, 4576918229304087675);
            int v25 = this.f(v7_5, v5_0, 4587366580439587226);
            int v26 = this.f(v7_5, v5_0, 4602678819172646912);
            int v28_2 = v10_15;
            int v27_1 = this.f(v7_5, v5_0, 4606732058837280358);
            int v11_5 = this.f(v7_5, v5_0, 4607092346807469998);
            long v31_1 = v28_2;
            double v29 = this.b(v7_5, v5_0, 0, 16);
            int v35_1 = this.b(v7_5, v5_0, 235, 255);
            double v37_1 = this.d(v7_5, v5_0);
            int v5_6 = new int[256];
            if ((v1_1 < 3) || (v3_12 < 3)) {
                v6_18 = 0;
                v7_11 = 0;
                v15_0 = 0;
                v39_1 = 0;
                v41_0 = 0;
                v43_1 = 0;
                v45_2 = 0;
            } else {
                double v6_7 = (v3_12 - 1);
                v39_1 = 0;
                v41_0 = 0;
                v43_1 = 0;
                v45_2 = 0;
                long v14_4 = 1;
                v7_11 = 0;
                v15_0 = 0;
                while (v14_4 < v6_7) {
                    double v47_1 = (v14_4 * v1_1);
                    int v9_3 = (v1_1 - 1);
                    int v10_16 = 1;
                    while (v10_16 < v9_3) {
                        int v52_0 = (v47_1 + v10_16);
                        int v13_4 = (v4_13[(v52_0 - 1)] & v8_3);
                        int v52_2 = ((v47_1 - v1_1) + v10_16);
                        long v55_3 = (v4_13[(v52_0 + 1)] & v8_3);
                        int v56_0 = ((v47_1 + v1_1) + v10_16);
                        double v57_2 = (v4_13[v52_2] & v8_3);
                        double v2_18 = (v4_13[v56_0] & v8_3);
                        int v12_9 = ((v4_13[v52_0] & v8_3) * 4);
                        double v8_5 = ((((v12_9 - v13_4) - v55_3) - v57_2) - v2_18);
                        int v58_5 = v6_7;
                        int v60_3 = v7_11;
                        v41_0 += ((double) v8_5);
                        v43_1 += ((double) (v8_5 * v8_5));
                        double v6_12 = (v4_13[(v52_2 - 1)] & 255);
                        double v8_8 = (v4_13[(v52_2 + 1)] & 255);
                        int v52_5 = (v4_13[(v56_0 - 1)] & 255);
                        double v2_22 = (v4_13[(v56_0 + 1)] & 255);
                        double v7_7 = (v55_3 * 2);
                        int v13_5 = (v13_4 * 2);
                        int v56_4 = (v2_18 * 2);
                        double v57_3 = (v57_2 * 2);
                        int v62_2 = v2_22;
                        long v55_8 = v6_12;
                        double v61_9 = v7_7;
                        double v6_15 = (Math.sqrt(((double) (((((v8_8 + v7_7) + v2_22) - ((v6_12 + v13_5) + v52_5)) * (((v8_8 + v7_7) + v2_22) - ((v6_12 + v13_5) + v52_5))) + ((((v52_5 + v56_4) + v2_22) - ((v6_12 + v57_3) + v8_8)) * (((v52_5 + v56_4) + v2_22) - ((v6_12 + v57_3) + v8_8)))))) / 4620693217682128896);
                        v39_1 += v6_15;
                        double v2_26 = Math.min(255, kotlin.ranges.a.d(((int) v6_15), 0));
                        v5_6[v2_26] = (v5_6[v2_26] + 1);
                        v7_11 = (v60_3 + 1);
                        v45_2 += ((double) Math.abs(((((((((v55_8 - v57_3) + v8_8) - v13_5) + v12_9) - v61_9) + v52_5) - v56_4) + v62_2)));
                        v15_0++;
                        v10_16++;
                        v6_7 = v58_5;
                        v8_3 = 255;
                    }
                    double v6 = 0;
                    v14_4++;
                    v8_3 = 255;
                    int v12 = 0;
                }
                v6_18 = 0;
            }
            int v12_6;
            long v43_2;
            if (v15_0 <= 0) {
                v12_6 = 0;
                v43_2 = 0;
            } else {
                double v8_11 = ((double) v15_0);
                v43_2 = (v43_1 / v8_11);
                v12_6 = kotlin.ranges.a.b((v43_2 - ((v41_0 / v8_11) * (v41_0 / v8_11))), 0);
            }
            double v41_3;
            if (v7_11 <= 0) {
                v41_3 = 0;
            } else {
                v41_3 = (v39_1 / ((double) v7_11));
            }
            long v43_0;
            double v39_0;
            if (v7_11 <= 0) {
                v39_0 = v43_2;
                v43_0 = 0;
            } else {
                v39_0 = v43_2;
                v43_0 = ((double) this.f(v5_6, v7_11, 4606732058837280358));
            }
            long v45_0;
            if (v15_0 <= 0) {
                v45_0 = 0;
            } else {
                v45_0 = ((Math.sqrt(4609753056924675352) * (v45_2 / ((double) v15_0))) / 4618441417868443648);
            }
            double v57_0;
            int v53;
            double v61_1;
            int v49_0;
            double v59_1;
            int v13_0;
            long v55_0;
            int v0_2;
            int v28_0;
            double v63_0;
            double v2_2;
            int v35_0;
            int v51_0;
            long v31_0;
            double v47_0 = this.e(v4_13, v1_1, v3_12);
            int v0_1 = p68.a();
            if (v0_1 == 0) {
                v13_0 = v3_12;
                v49_0 = 0;
                v51_0 = 0;
                v53 = 0;
                v55_0 = 0;
                v57_0 = 0;
                v63_0 = 0;
                v2_2 = v31_1;
                v31_0 = v35_1;
                v0_2 = v4_13;
                v28_0 = v11_5;
                v35_0 = v12_6;
                v59_1 = 0;
                v61_1 = 0;
            } else {
                int v9_2;
                if (v0_1.length != 0) {
                    v9_2 = v6_18;
                } else {
                    v9_2 = 1;
                }
                if (v9_2 != 0) {
                } else {
                    double v2_3 = v0_1.length;
                    int v5_1 = v0_1.length;
                    int v0_3 = v6_18;
                    int v10_0 = v0_3;
                    double v6_1 = 0;
                    double v8_1 = 0;
                    long v14_0 = 0;
                    int v16_0 = 0;
                    double v18_0 = 0;
                    int v49_1 = 0;
                    int v51_1 = 0;
                    long v55_1 = 0;
                    while (v10_0 < v5_1) {
                        int v28_1;
                        double v57_1 = v5_1;
                        int v5_4 = v0_1[v10_0];
                        int v58_0 = v10_0;
                        int v60_2 = v11_5;
                        int v10_8 = ((v5_4 >> 16) & 255);
                        double v61_3 = v12_6;
                        int v12_3 = ((v5_4 >> 8) & 255);
                        int v5_5 = (v5_4 & 255);
                        int v13_1 = v3_12;
                        double v59_3 = v4_13;
                        v8_1 += ((long) v10_8);
                        v6_1 += ((long) v12_3);
                        v14_0 += ((long) v5_5);
                        int v3_6 = Math.max(v10_8, Math.max(v12_3, v5_5));
                        double v4_11 = Math.min(v10_8, Math.min(v12_3, v5_5));
                        if (v3_6 <= 16) {
                            v28_1 = v12_3;
                        } else {
                            v28_1 = v12_3;
                            v16_0 += (((double) (v3_6 - v4_11)) / ((double) v3_6));
                            v0_3++;
                        }
                        double v65_1 = ((double) (v10_8 - v28_1));
                        int v10_13 = ((((double) (v10_8 + v28_1)) * 4602678819172646912) - ((double) v5_5));
                        v18_0 += v65_1;
                        v49_1 += v10_13;
                        v51_1 += (v65_1 * v65_1);
                        v55_1 += (v10_13 * v10_13);
                        v10_0 = (v58_0 + 1);
                        v3_12 = v13_1;
                        v5_1 = v57_1;
                        v4_13 = v59_3;
                        v11_5 = v60_2;
                        v12_6 = v61_3;
                    }
                    long v14_2;
                    v13_0 = v3_12;
                    double v8_2 = ((double) v2_3);
                    int v10_2 = (((double) v14_0) / v8_2);
                    if (v0_3 <= 0) {
                        v14_2 = 0;
                    } else {
                        v14_2 = (v16_0 / ((double) v0_3));
                    }
                    double v18_2 = ((v18_0 / v8_2) * (v18_0 / v8_2));
                    int v67_2 = (((double) v8_1) / v8_2);
                    int v16_1 = (((double) v6_1) / v8_2);
                    int v49_3 = ((v49_1 / v8_2) * (v49_1 / v8_2));
                    double v6_5 = (v16_1 + 4517329193108106637);
                    v49_0 = v67_2;
                    v57_0 = (Math.sqrt(((Math.sqrt(kotlin.ranges.a.b(((v51_1 / v8_2) - v18_2), 0)) * Math.sqrt(kotlin.ranges.a.b(((v51_1 / v8_2) - v18_2), 0))) + (Math.sqrt(kotlin.ranges.a.b(((v55_1 / v8_2) - v49_3), 0)) * Math.sqrt(kotlin.ranges.a.b(((v55_1 / v8_2) - v49_3), 0))))) + (Math.sqrt((v18_2 + v49_3)) * 4599075939470750515));
                    v63_0 = (v10_2 / v6_5);
                    v53 = v10_2;
                    v55_0 = v14_2;
                    v51_0 = v16_1;
                    v2_2 = v31_1;
                    v31_0 = v35_1;
                    v0_2 = v4_13;
                    v28_0 = v11_5;
                    v35_0 = v12_6;
                    v59_1 = (v67_2 - v10_2);
                    v61_1 = (v67_2 / v6_5);
                }
            }
            return new com.yunke.base.probe.e(v20, v22, v24, v25, v26, v27_1, v28_0, v29, v31_0, v37_1, v35_0, (v35_0 / (v2_2 + 4607182418800017408)), v39_0, v41_3, v43_0, v45_0, v47_0, v49_0, v51_0, v53, v55_0, v57_0, v59_1, v61_1, v63_0, com.yunke.base.probe.c.a.a(v0_2, v1_1, v13_0));
        } else {
            return this.c();
        }
    }

    public final double b(int[] p5, int p6, int p7, int p8)
    {
        if (p6 > 0) {
            long v0 = 0;
            if (p7 <= p8) {
                while(true) {
                    v0 += ((long) p5[p7]);
                    if (p7 == p8) {
                        break;
                    }
                    p7++;
                }
            }
            return (((double) v0) / ((double) p6));
        } else {
            return 0;
        }
    }

    public final com.yunke.base.probe.e c()
    {
        return new com.yunke.base.probe.e(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    public final double d(int[] p9, int p10)
    {
        double v0 = 0;
        if (p10 > 0) {
            this = 0;
            while (this < 256) {
                double v2_3 = p9[this];
                if (v2_3 > 0) {
                    double v2_0 = (((double) v2_3) / ((double) p10));
                    v0 -= (v2_0 * (Math.log(v2_0) / Math.log(4611686018427387904)));
                }
                this++;
            }
            return v0;
        } else {
            return 0;
        }
    }

    public final double e(byte[] p21, int p22, int p23)
    {
        double v0_0 = (p22 / 8);
        int v1_0 = 8;
        long v2_1 = (p23 / 8);
        if ((v0_0 > 0) && (v2_1 > 0)) {
            int v5_1 = (v0_0 * v2_1);
            double[] v6 = new double[v5_1];
            int v8 = 0;
            int v9 = 0;
            while (v8 < v2_1) {
                int v10 = 0;
                while (v10 < v0_0) {
                    long v11_0 = 0;
                    long v13_0 = 0;
                    int v15 = 0;
                    while (v15 < v1_0) {
                        int v7 = 0;
                        while (v7 < v1_0) {
                            int v1_5 = (p21[(((((v8 * 8) + v15) * p22) + (v10 * 8)) + v7)] & 255);
                            v11_0 += ((long) v1_5);
                            v13_0 += ((long) (v1_5 * v1_5));
                            v7++;
                            v1_0 = 8;
                        }
                        v15++;
                        v1_0 = 8;
                    }
                    int v1_3 = (v9 + 1);
                    v6[v9] = Math.sqrt(kotlin.ranges.a.b(((((double) v13_0) / ((double) 64)) - ((((double) v11_0) / ((double) 64)) * (((double) v11_0) / ((double) 64)))), 0));
                    v10++;
                    v9 = v1_3;
                    v1_0 = 8;
                }
                v8++;
                v1_0 = 8;
            }
            kotlin.collections.h.w(v6);
            return v6[kotlin.ranges.a.l(((int) (((double) v5_1) * 4591870180066957722)), 0, (v5_1 - 1))];
        } else {
            return 0;
        }
    }

    public final int f(int[] p5, int p6, double p7)
    {
        int v4_0 = 0;
        if (p6 > 0) {
            double vtmp1 = Math.max(4607182418800017408, (p7 * ((double) p6)));
            long v0_0 = 0;
            while (v4_0 < 256) {
                v0_0 += ((long) p5[v4_0]);
                if (((double) v0_0) < vtmp1) {
                    v4_0++;
                } else {
                    return v4_0;
                }
            }
            return 255;
        } else {
            return 0;
        }
    }
}
