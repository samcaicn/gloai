package com.oplus.wrapper.view;

import android.graphics.Rect;
import android.view.WindowInsets;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WindowInsets {
    private final android.view.WindowInsets mWindowInsets;

    public WindowInsets(Rect systemWindowInsets) {
        this.mWindowInsets = new android.view.WindowInsets(systemWindowInsets);
    }

    public android.view.WindowInsets getWindowInsets() {
        return this.mWindowInsets;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Type {
        private Type() {
        }

        public static String toString(int types) {
            return WindowInsets.Type.toString(types);
        }
    }
}
