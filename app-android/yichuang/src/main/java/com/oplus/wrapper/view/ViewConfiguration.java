package com.oplus.wrapper.view;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ViewConfiguration {
    public static final int DEFAULT_LONG_PRESS_TIMEOUT = getDefaultLongPressTimeout();
    private final android.view.ViewConfiguration mViewConfiguration;

    public ViewConfiguration(android.view.ViewConfiguration viewConfiguration) {
        this.mViewConfiguration = viewConfiguration;
    }

    private static int getDefaultLongPressTimeout() {
        return 400;
    }

    public android.view.ViewConfiguration get(Context context) {
        return android.view.ViewConfiguration.get(context);
    }
}
