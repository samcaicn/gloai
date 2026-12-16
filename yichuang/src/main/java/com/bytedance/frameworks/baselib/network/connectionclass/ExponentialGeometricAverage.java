package com.bytedance.frameworks.baselib.network.connectionclass;

import com.bytedance.applog.throttle.CongestionController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class ExponentialGeometricAverage {
    private int mCount;
    private final int mCutover;
    private final double mDecayConstant;
    private double mValue = -1.0d;

    public ExponentialGeometricAverage(double d) {
        this.mDecayConstant = d;
        this.mCutover = d == 0.0d ? CongestionController.MAX_REQUEST_FREQUENCY_REALTIME : (int) Math.ceil(1.0d / d);
    }

    public void addMeasurement(double d) {
        double d2;
        double log;
        double d3 = 1.0d - this.mDecayConstant;
        int i = this.mCount;
        if (i <= this.mCutover) {
            if (i > 0) {
                double d4 = i;
                double d5 = (d3 * d4) / (d4 + 1.0d);
                d2 = 1.0d - d5;
                log = d5 * Math.log(this.mValue);
            }
            this.mValue = d;
            this.mCount++;
        }
        log = d3 * Math.log(this.mValue);
        d2 = this.mDecayConstant;
        d = Math.exp(log + (d2 * Math.log(d)));
        this.mValue = d;
        this.mCount++;
    }

    public double getAverage() {
        return this.mValue;
    }

    public void reset() {
        this.mValue = -1.0d;
        this.mCount = 0;
    }
}
