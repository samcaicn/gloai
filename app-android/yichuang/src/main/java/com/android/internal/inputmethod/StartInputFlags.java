package com.android.internal.inputmethod;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public @interface StartInputFlags {
    public static final int INITIAL_CONNECTION = 4;
    public static final int IS_TEXT_EDITOR = 2;
    public static final int VIEW_HAS_FOCUS = 1;
    public static final int WINDOW_GAINED_FOCUS = 8;
}
