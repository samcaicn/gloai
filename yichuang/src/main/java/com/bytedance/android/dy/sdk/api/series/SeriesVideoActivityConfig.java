package com.bytedance.android.dy.sdk.api.series;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class SeriesVideoActivityConfig {
    public int currentIndex;
    public int defaultLockIndex;
    public Long seriesId;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class Builder {
        public int currentIndex;
        private int defaultLockIndex;
        private Long seriesId;

        public SeriesVideoActivityConfig build() {
            return new SeriesVideoActivityConfig(this);
        }

        public Builder setCurrentIndex(int i) {
            this.currentIndex = i;
            return this;
        }

        public Builder setDefaultLockIndex(int i) {
            this.defaultLockIndex = i;
            return this;
        }

        public Builder setSeriesId(Long l) {
            this.seriesId = l;
            return this;
        }
    }

    private SeriesVideoActivityConfig() {
    }

    private SeriesVideoActivityConfig(Builder builder) {
        this.seriesId = builder.seriesId;
        this.currentIndex = builder.currentIndex;
        this.defaultLockIndex = builder.defaultLockIndex;
    }
}
