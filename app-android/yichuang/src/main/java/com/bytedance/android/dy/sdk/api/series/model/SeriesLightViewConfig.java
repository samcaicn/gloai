package com.bytedance.android.dy.sdk.api.series.model;

import com.bytedance.android.dy.sdk.api.series.listener.SeriesLightUIListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class SeriesLightViewConfig {
    public boolean showLoadingUI;
    public boolean showPauseUI;
    public SeriesLightUIListener uiListener;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class Builder {
        private boolean showLoadingUI;
        private boolean showPauseUI;
        private SeriesLightUIListener uiListener;

        public Builder UIListener(SeriesLightUIListener seriesLightUIListener) {
            this.uiListener = seriesLightUIListener;
            return this;
        }

        public SeriesLightViewConfig build() {
            return new SeriesLightViewConfig(this);
        }

        public Builder showLoadingUI(boolean z) {
            this.showLoadingUI = z;
            return this;
        }

        public Builder showPauseUI(boolean z) {
            this.showPauseUI = z;
            return this;
        }
    }

    private SeriesLightViewConfig(Builder builder) {
        this.showLoadingUI = builder.showLoadingUI;
        this.showPauseUI = builder.showPauseUI;
        this.uiListener = builder.uiListener;
    }
}
