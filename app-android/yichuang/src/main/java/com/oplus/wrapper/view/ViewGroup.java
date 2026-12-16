package com.oplus.wrapper.view;

import android.view.ViewGroup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ViewGroup {
    private ViewGroup() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class MarginLayoutParams {
        private final ViewGroup.MarginLayoutParams mMarginLayoutParams;

        public MarginLayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.mMarginLayoutParams = marginLayoutParams;
        }

        public void setMarginsRelative(int start, int top, int end, int bottom) {
            this.mMarginLayoutParams.setMarginsRelative(start, top, end, bottom);
        }
    }
}
