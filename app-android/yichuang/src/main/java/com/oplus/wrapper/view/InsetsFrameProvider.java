package com.oplus.wrapper.view;

import android.graphics.Insets;
import android.view.InsetsFrameProvider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InsetsFrameProvider {
    public static final int SOURCE_DISPLAY = getSourceDisplay();
    private final android.view.InsetsFrameProvider mTarget;

    public InsetsFrameProvider(Object owner, int index, int type) {
        this.mTarget = new android.view.InsetsFrameProvider(owner, index, type);
    }

    public int getIndex() {
        return this.mTarget.getIndex();
    }

    public int getType() {
        return this.mTarget.getType();
    }

    public Insets getInsetsSize() {
        return this.mTarget.getInsetsSize();
    }

    private static int getSourceDisplay() {
        return 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class InsetsSizeOverride {
        private final InsetsFrameProvider.InsetsSizeOverride mTarget;

        public InsetsSizeOverride(int windowType, Insets insetsSize) {
            this.mTarget = new InsetsFrameProvider.InsetsSizeOverride(windowType, insetsSize);
        }

        public String toString() {
            return this.mTarget.toString();
        }
    }
}
