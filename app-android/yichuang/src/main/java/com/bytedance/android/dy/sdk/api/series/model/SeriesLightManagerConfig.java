package com.bytedance.android.dy.sdk.api.series.model;

import com.bytedance.android.dy.sdk.api.series.listener.SeriesLightPlayerListener;
import com.bytedance.android.dy.sdk.api.series.listener.SeriesLightStatusListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class SeriesLightManagerConfig {
    public SeriesLightPlayerListener playerListener;
    public SeriesLightStatusListener statusListener;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class Builder {
        private SeriesLightPlayerListener playerListener;
        private SeriesLightStatusListener statusListener;

        public SeriesLightManagerConfig build() {
            return new SeriesLightManagerConfig(this);
        }

        public Builder playerListener(SeriesLightPlayerListener seriesLightPlayerListener) {
            this.playerListener = seriesLightPlayerListener;
            return this;
        }

        public Builder statusListener(SeriesLightStatusListener seriesLightStatusListener) {
            this.statusListener = seriesLightStatusListener;
            return this;
        }
    }

    private SeriesLightManagerConfig(Builder builder) {
        this.playerListener = builder.playerListener;
        this.statusListener = builder.statusListener;
    }
}
