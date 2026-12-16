package com.airbnb.lottie.opt;

import com.airbnb.lottie.opt.OptConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class IntelligentFrameRateOptimizer {
    private static final long NANOS_TO_MILLIS = 1000000;
    private float frameRate = -1.0f;
    private long lastUpdateTimeNanos = -1;
    private long updateMinGapNanos = 16000000;

    private void init(float f) {
        this.frameRate = f;
        if (f >= 24.0f) {
            if (OptConfig.Settings.isLowDevice) {
                this.updateMinGapNanos = 32000000L;
                return;
            } else {
                this.updateMinGapNanos = 16000000L;
                return;
            }
        }
        if (OptConfig.Settings.isLowDevice) {
            this.updateMinGapNanos = 48000000L;
        } else {
            this.updateMinGapNanos = 32000000L;
        }
    }

    public boolean optimizer(float f, long j) {
        if (this.frameRate != f) {
            init(f);
        }
        long j2 = this.lastUpdateTimeNanos;
        if (j2 > 0 && j - j2 < this.updateMinGapNanos) {
            return true;
        }
        this.lastUpdateTimeNanos = j;
        return false;
    }
}
