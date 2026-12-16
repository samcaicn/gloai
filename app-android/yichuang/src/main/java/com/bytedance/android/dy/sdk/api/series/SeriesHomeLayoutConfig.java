package com.bytedance.android.dy.sdk.api.series;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class SeriesHomeLayoutConfig {
    public static final int AUTO_FIT_BOTTOM_OFFSET = -1;
    public int bottomOffset;
    public boolean hideTitle;
    public JSONObject series;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class Builder {
        private int bottomOffset = -1;
        private boolean hideTitle = false;
        private JSONObject series;

        public Builder bottomOffset(int i) {
            this.bottomOffset = i;
            return this;
        }

        public SeriesHomeLayoutConfig build() {
            return new SeriesHomeLayoutConfig(this);
        }

        public Builder setHideTitle(boolean z) {
            this.hideTitle = z;
            return this;
        }

        public Builder setSeries(JSONObject jSONObject) {
            this.series = jSONObject;
            return this;
        }
    }

    private SeriesHomeLayoutConfig() {
        this.hideTitle = false;
    }

    private SeriesHomeLayoutConfig(Builder builder) {
        this.hideTitle = false;
        this.bottomOffset = builder.bottomOffset;
        this.series = builder.series;
        this.hideTitle = builder.hideTitle;
    }
}
