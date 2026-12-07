package com.yunke.live.business.hook.audio;
public final class MicNoiseFilter {
    public static final com.yunke.live.business.hook.audio.MicNoiseFilter$Companion Companion = None;
    public static final float EXPANDER_RATIO = 64;
    public static final float EXPANDER_SMOOTH = 1050253722;
    public static final float EXPANDER_THRESHOLD = 1014350479;
    public static final float HIGHPASS_HZ = 17096;
    public static final float LOWPASS_HZ = 4569984;
    private final int channels;
    private boolean enabled;
    private float expanderGain;
    private final float[] hpA1;
    private final float[] hpA2;
    private final float[] hpB0;
    private final float[] hpB1;
    private final float[] hpB2;
    private final float[] hpX1;
    private final float[] hpX2;
    private final float[] hpY1;
    private final float[] hpY2;
    private final float[] lpA1;
    private final float[] lpA2;
    private final float[] lpB0;
    private final float[] lpB1;
    private final float[] lpB2;
    private final float[] lpX1;
    private final float[] lpX2;
    private final float[] lpY1;
    private final float[] lpY2;
    private final float outputGain;
    private final int sampleRate;

    static MicNoiseFilter()
    {
        com.yunke.live.business.hook.audio.MicNoiseFilter.Companion = new com.yunke.live.business.hook.audio.MicNoiseFilter$Companion(0);
        return;
    }

    public MicNoiseFilter(int p1, int p2)
    {
        this.sampleRate = p1;
        this.channels = p2;
        int v1_11 = new float[p2];
        this.hpB0 = v1_11;
        int v1_21 = new float[p2];
        this.hpB1 = v1_21;
        int v1_22 = new float[p2];
        this.hpB2 = v1_22;
        int v1_23 = new float[p2];
        this.hpA1 = v1_23;
        int v1_1 = new float[p2];
        this.hpA2 = v1_1;
        int v1_2 = new float[p2];
        this.hpX1 = v1_2;
        int v1_3 = new float[p2];
        this.hpX2 = v1_3;
        int v1_4 = new float[p2];
        this.hpY1 = v1_4;
        int v1_5 = new float[p2];
        this.hpY2 = v1_5;
        int v1_6 = new float[p2];
        this.lpB0 = v1_6;
        int v1_7 = new float[p2];
        this.lpB1 = v1_7;
        int v1_8 = new float[p2];
        this.lpB2 = v1_8;
        int v1_9 = new float[p2];
        this.lpA1 = v1_9;
        int v1_10 = new float[p2];
        this.lpA2 = v1_10;
        int v1_12 = new float[p2];
        this.lpX1 = v1_12;
        int v1_13 = new float[p2];
        this.lpX2 = v1_13;
        int v1_14 = new float[p2];
        this.lpY1 = v1_14;
        int v1_15 = new float[p2];
        this.lpY2 = v1_15;
        this.expanderGain = 1065353216;
        this.enabled = 1;
        this.outputGain = 1068792545;
        this.computeBiquadHighpass(1120403456);
        this.computeBiquadLowpass(1169915904);
        return;
    }

    private final void computeBiquadHighpass(float p10)
    {
        int v0_7 = ((double) ((p10 * 1086918619) / ((float) this.sampleRate)));
        float v10_4 = ((float) Math.cos(v0_7));
        int v0_3 = (((float) Math.sin(v0_7)) / 1068827777);
        float v2_0 = (v10_4 + 1065353216);
        float v2_1 = (- v2_0);
        float v4 = (v0_3 + 1065353216);
        float v10_2 = (v10_4 * -1073741824);
        float v1_2 = (1065353216 - v0_3);
        int v0_5 = this.channels;
        int v5_1 = 0;
        while (v5_1 < v0_5) {
            float v7_0 = ((v2_0 / 1073741824) / v4);
            this.hpB0[v5_1] = v7_0;
            this.hpB1[v5_1] = (v2_1 / v4);
            this.hpB2[v5_1] = v7_0;
            this.hpA1[v5_1] = (v10_2 / v4);
            this.hpA2[v5_1] = (v1_2 / v4);
            v5_1++;
        }
        return;
    }

    private final void computeBiquadLowpass(float p10)
    {
        int v0_7 = ((double) ((p10 * 1086918619) / ((float) this.sampleRate)));
        float v10_4 = ((float) Math.cos(v0_7));
        int v0_3 = (((float) Math.sin(v0_7)) / 1068827777);
        float v2_0 = (1065353216 - v10_4);
        float v4 = (v0_3 + 1065353216);
        float v10_2 = (v10_4 * -1073741824);
        float v1_2 = (1065353216 - v0_3);
        int v0_5 = this.channels;
        int v5_1 = 0;
        while (v5_1 < v0_5) {
            float v7_0 = ((v2_0 / 1073741824) / v4);
            this.lpB0[v5_1] = v7_0;
            this.lpB1[v5_1] = (v2_0 / v4);
            this.lpB2[v5_1] = v7_0;
            this.lpA1[v5_1] = (v10_2 / v4);
            this.lpA2[v5_1] = (v1_2 / v4);
            v5_1++;
        }
        return;
    }

    private final float softLimit(float p4)
    {
        float v3_0 = Math.abs(p4);
        if (v3_0 > 1061997773) {
            float v3_3 = (v3_0 - 1061997773);
            return (kotlin.ranges.a.g((((kotlin.ranges.a.c((1065353216 - (1075838976 * v3_3)), 1036831949) * v3_3) / 1073741824) + 1061997773), 1065017672) * Math.signum(p4));
        } else {
            return p4;
        }
    }

    public final boolean isEnabled()
    {
        return this.enabled;
    }

    public final void process(byte[] p18, int p19, int p20)
    {
        byte v0_0 = this;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "pcm");
        if ((this.enabled) && (p19 >= 4)) {
            int v2_1 = (p19 / 2);
            int v3_0 = 0;
            int v4_0 = 0;
            while (v4_0 < v2_1) {
                byte v6_12 = (v4_0 % p20);
                float v7_4 = (v4_0 * 2);
                int v9_2 = (v7_4 + 1);
                int v8_26 = (((float) ((p18[v7_4] & 255) | (p18[v9_2] << 8))) / 1191182336);
                float[] v11_0 = this.hpX1;
                float v12_0 = v11_0[v6_12];
                float[] v13_0 = this.hpX2;
                float[] v14_1 = this.hpY1;
                float[] v15_1 = this.hpY2;
                int v5_9 = ((((this.hpB2[v6_12] * v13_0[v6_12]) + ((this.hpB1[v6_12] * v12_0) + (this.hpB0[v6_12] * v8_26))) - (v0_0.hpA1[v6_12] * v14_1[v6_12])) - (v0_0.hpA2[v6_12] * v15_1[v6_12]));
                v13_0[v6_12] = v12_0;
                v11_0[v6_12] = v8_26;
                v15_1[v6_12] = v14_1[v6_12];
                v14_1[v6_12] = v5_9;
                float[] v11_1 = this.lpX1;
                float v12_1 = v11_1[v6_12];
                float[] v13_1 = this.lpX2;
                float[] v14_3 = this.lpY1;
                float[] v15_3 = this.lpY2;
                int v8_9 = ((((this.lpB2[v6_12] * v13_1[v6_12]) + ((this.lpB1[v6_12] * v12_1) + (this.lpB0[v6_12] * v5_9))) - (v0_0.lpA1[v6_12] * v14_3[v6_12])) - (v0_0.lpA2[v6_12] * v15_3[v6_12]));
                v13_1[v6_12] = v12_1;
                v11_1[v6_12] = v5_9;
                v15_3[v6_12] = v14_3[v6_12];
                v14_3[v6_12] = v8_9;
                int v5_14 = ((int) (this.softLimit((v8_9 * this.outputGain)) * 1191181824));
                p18[v7_4] = ((byte) (v5_14 & 255));
                p18[v9_2] = ((byte) (v5_14 >> 8));
                v4_0++;
            }
            byte v6_0 = 0;
            int v4_1 = 0;
            while (v4_1 < v2_1) {
                int v8_13 = (v4_1 * 2);
                v6_0 += ((double) ((((float) ((p18[(v8_13 + 1)] << 8) | (p18[v8_13] & 255))) / 1191182336) * (((float) ((p18[(v8_13 + 1)] << 8) | (p18[v8_13] & 255))) / 1191182336)));
                v4_1++;
            }
            int v4_4 = ((float) Math.sqrt((v6_0 / ((double) v2_1))));
            float v7_0 = 1065353216;
            if (v4_4 < 1014350479) {
                v7_0 = kotlin.ranges.a.k(((float) Math.pow(4621819117588971520, ((double) (((- (((float) Math.log10(((double) (1014350479 / (v4_4 + 814313567))))) * 1101004800)) * 1065353216) / 1101004800)))), 0, 1065353216);
            }
            int v4_16 = this.expanderGain;
            float v7_3 = (((v7_0 - v4_16) * 1050253722) + v4_16);
            this.expanderGain = v7_3;
            if (v7_3 >= 1065185444) {
                return;
            }
            while (v3_0 < v2_1) {
                byte v0_3 = (v3_0 * 2);
                int v5_22 = (v0_3 + 1);
                int v4_23 = kotlin.ranges.a.l(((int) (((float) ((p18[v0_3] & 255) | (p18[v5_22] << 8))) * v7_3)), -32768, 32767);
                p18[v0_3] = ((byte) (v4_23 & 255));
                p18[v5_22] = ((byte) (v4_23 >> 8));
                v3_0++;
            }
        }
        return;
    }

    public final void reset()
    {
        kotlin.collections.h.o(this.hpX1, 0, 0, 0, 6, 0);
        kotlin.collections.h.o(this.hpX2, 0, 0, 0, 6, 0);
        kotlin.collections.h.o(this.hpY1, 0, 0, 0, 6, 0);
        kotlin.collections.h.o(this.hpY2, 0, 0, 0, 6, 0);
        kotlin.collections.h.o(this.lpX1, 0, 0, 0, 6, 0);
        kotlin.collections.h.o(this.lpX2, 0, 0, 0, 6, 0);
        kotlin.collections.h.o(this.lpY1, 0, 0, 0, 6, 0);
        kotlin.collections.h.o(this.lpY2, 0, 0, 0, 6, 0);
        this.expanderGain = 1065353216;
        return;
    }

    public final void setEnabled(boolean p1)
    {
        this.enabled = p1;
        return;
    }
}
