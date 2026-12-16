package com.bytedance.android.dy.sdk.api.c2card;

import androidx.appcompat.widget.ActivityChooserView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class C2CardActivityConfig {
    public String backgroundColor;
    public int maxCount;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class Builder {
        private String backgroundColor;
        private int maxCount = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;

        public C2CardActivityConfig build() {
            return new C2CardActivityConfig(this);
        }

        public Builder setBackgroundColor(String str) {
            this.backgroundColor = str;
            return this;
        }

        public Builder setMaxCount(int i) {
            this.maxCount = i;
            return this;
        }
    }

    private C2CardActivityConfig() {
        this.maxCount = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    }

    private C2CardActivityConfig(Builder builder) {
        this.maxCount = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.maxCount = builder.maxCount;
        this.backgroundColor = builder.backgroundColor;
    }
}
