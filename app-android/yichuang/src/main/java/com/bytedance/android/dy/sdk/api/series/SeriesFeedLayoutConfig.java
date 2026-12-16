package com.bytedance.android.dy.sdk.api.series;

import com.bytedance.android.dy.sdk.api.feed.FeedLayoutLoadListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class SeriesFeedLayoutConfig {
    public static final int AUTO_FIT_BOTTOM_OFFSET = -1;
    public int bottomOffset;
    private int currentIndex;
    private int defaultLockIndex;
    private FeedLayoutLoadListener loadListener;
    private SeriesFeedLayoutPlayerListener playerListener;
    public Long seriesId;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class Builder {
        private int bottomOffset = -1;
        private int currentIndex;
        private int defaultLockIndex;
        private FeedLayoutLoadListener loadListener;
        private SeriesFeedLayoutPlayerListener playerListener;
        private Long seriesId;

        public Builder bottomOffset(int i) {
            this.bottomOffset = i;
            return this;
        }

        public SeriesFeedLayoutConfig build() {
            return new SeriesFeedLayoutConfig(this);
        }

        public Builder loadListener(FeedLayoutLoadListener feedLayoutLoadListener) {
            this.loadListener = feedLayoutLoadListener;
            return this;
        }

        public Builder playerListener(SeriesFeedLayoutPlayerListener seriesFeedLayoutPlayerListener) {
            this.playerListener = seriesFeedLayoutPlayerListener;
            return this;
        }

        public Builder setCurrentIndex(int i) {
            this.currentIndex = i;
            return this;
        }

        public Builder setDefaultLockIndex(int i) {
            this.defaultLockIndex = i;
            return this;
        }

        public Builder setSeriesId(long j) {
            this.seriesId = Long.valueOf(j);
            return this;
        }
    }

    private SeriesFeedLayoutConfig() {
    }

    private SeriesFeedLayoutConfig(Builder builder) {
        this.bottomOffset = builder.bottomOffset;
        this.loadListener = builder.loadListener;
        this.playerListener = builder.playerListener;
        this.seriesId = builder.seriesId;
        this.currentIndex = builder.currentIndex;
        this.defaultLockIndex = builder.defaultLockIndex;
    }
}
